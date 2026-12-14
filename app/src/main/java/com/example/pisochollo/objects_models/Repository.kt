package com.example.pisochollo.objects_models

import com.example.pisochollo.R
import com.example.pisochollo.models.Piso
import com.example.pisochollo.models.ZonaDestacada

object Repository {

    val listPisos: List<Piso> = listOf(
        Piso(
            "Malasaña, Madrid",
            "340.000 €",
            "32 m²",
            "4º Interior sin ascensor",
            "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=500"
        ),
        Piso(
            "El Born, Barcelona",
            "415.000 €",
            "45 m²",
            "2º Exterior con balcón",
            "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=500"
        ),
        Piso(
            "Triana, Sevilla",
            "230.000 €",
            "68 m²",
            "1º Exterior",
            "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?w=500"
        ),
        Piso(
            "Ruzafa, Valencia",
            "265.000 €",
            "74 m²",
            "3º con ascensor",
            "https://images.unsplash.com/photo-1484154218962-a197022b5858?w=500"
        ),
        Piso(
            "Centro, Málaga",
            "310.000 €",
            "52 m²",
            "Ático 5º",
            "https://images.unsplash.com/photo-1493809842364-78817add7ffb?w=500"
        ),
        Piso(
            "Casco Viejo, Bilbao",
            "295.000 €",
            "61 m²",
            "2º Exterior",
            "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?w=500"
        ),
        Piso(
            "San Ildefonso, Jaén",
            "135.000 €",
            "95 m²",
            "3º Exterior luminoso",
            "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=500"
        ),
        Piso(
            "Salamanca, Madrid",
            "790.000 €",
            "85 m²",
            "1º Reformado",
            "https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?w=500"
        ),
        Piso(
            "Gràcia, Barcelona",
            "380.000 €",
            "55 m²",
            "Bajo con patio",
            "https://images.unsplash.com/photo-1600607687939-ce8a6c25118c?w=500"
        ),
        Piso(
            "Albaicín, Granada",
            "210.000 €",
            "58 m²",
            "2º con vistas",
            "https://images.unsplash.com/photo-1600566753190-17f0baa2a6c3?w=500"
        )
    )

    val listZonasDestacadas: List<ZonaDestacada> = listOf(
        ZonaDestacada("Madrid Centro", "390k € media", R.drawable.ic_city),
        ZonaDestacada("Barcelona", "410k € media", R.drawable.ic_city),
        ZonaDestacada("Costa del Sol", "310k € media", R.drawable.ic_city),
        ZonaDestacada("Valencia", "250k € media", R.drawable.ic_city),
        ZonaDestacada("Andalucía Interior", "145k € media", R.drawable.ic_city),
        ZonaDestacada("Norte", "285k € media", R.drawable.ic_city)
    )
}
