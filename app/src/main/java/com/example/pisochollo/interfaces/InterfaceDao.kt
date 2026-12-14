package com.example.pisochollo.interfaces

import com.example.pisochollo.models.Piso
import com.example.pisochollo.models.ZonaDestacada

interface InterfaceDao {
    fun getDataPisos(): List<Piso>
    fun getZonasDestacadas(): List<ZonaDestacada>
}
