package com.example.pisochollo.dao

import com.example.pisochollo.interfaces.InterfaceDao
import com.example.pisochollo.models.Piso
import com.example.pisochollo.models.ZonaDestacada
import com.example.pisochollo.objects_models.Repository

class DaoPisos private constructor() : InterfaceDao {

    companion object {
        val myDao: DaoPisos by lazy {
            DaoPisos()
        }
    }

    override fun getDataPisos(): List<Piso> = Repository.listPisos

    override fun getZonasDestacadas(): List<ZonaDestacada> = Repository.listZonasDestacadas
}
