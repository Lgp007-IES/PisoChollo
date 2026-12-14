package com.example.pisochollo.models

class Piso(
    var barrioCiudad: String,
    var precio: String,
    var m2: String,
    var planta: String,
    var imagen: String
) {
    override fun toString(): String {
        return "Piso(barrioCiudad='$barrioCiudad', precio='$precio', m2='$m2', planta='$planta', imagen='$imagen')"
    }
}
