package com.example.applemac_grupo14.model

data class Ambito(val id: Int, val nombre: String)

data class Categoria(val id: Int, val nombre: String, val idAmbito: Int)

data class Actividad(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val idCategoria: Int
)

data class Registro(
    val id: Int,
    val idUsuario: Int,
    val idActividad: Int,
    val fechaHora: String,
    val intensidad: Int,
    val contexto: String = "",
    val nota: String = "",
    val estado: String = "Activo"
)


object Catalogo {
    val ambitos = listOf(
        Ambito(1, "Neurodesarrollo"),
        Ambito(2, "DBT"),
        Ambito(3, "Ánimo"),
        Ambito(4, "Adicciones")
    )

    val categorias = listOf(
        Categoria(1, "Rutinas", 1),
        Categoria(2, "Sobrecarga", 1),
        Categoria(3, "Habilidades", 2),
        Categoria(4, "Regulación emocional", 2),
        Categoria(5, "Check-in de ánimo", 3),
        Categoria(6, "Impulsos", 4),
        Categoria(7, "Acciones protectoras", 4)
    )

    val actividades = listOf(
        Actividad(1, "Rutina de mañana", "Organizar tareas del día", 1),
        Actividad(2, "Pausa por sobrecarga", "Descanso ante exceso de estímulos", 2),
        Actividad(3, "Atención plena", "Práctica de mindfulness", 3),
        Actividad(4, "Tolerancia al malestar", "Estrategia para momentos difíciles", 4),
        Actividad(5, "Check-in diario", "Estado de ánimo e intensidad", 5),
        Actividad(6, "Registro de impulso", "Nivel de craving y desencadenante", 6),
        Actividad(7, "Llamar a una persona de apoyo", "Acción protectora", 7)
    )

    fun categoriasDe(idAmbito: Int) = categorias.filter { it.idAmbito == idAmbito }
    fun actividadesDe(idCategoria: Int) = actividades.filter { it.idCategoria == idCategoria }
    fun actividadPorId(id: Int) = actividades.firstOrNull { it.id == id }

    fun ambitoDeActividad(idActividad: Int): Ambito? {
        val actividad = actividadPorId(idActividad) ?: return null
        val categoria = categorias.firstOrNull { it.id == actividad.idCategoria } ?: return null
        return ambitos.firstOrNull { it.id == categoria.idAmbito }
    }
}

object RegistroRepositorio {
    private val registros = mutableListOf<Registro>()

    fun agregar(registro: Registro) { registros.add(registro) }

    fun eliminar(id: Int) { registros.removeAll { it.id == id } }

    fun deUsuario(idUsuario: Int): List<Registro> =
        registros.filter { it.idUsuario == idUsuario }
            .sortedByDescending { it.fechaHora }

    fun siguienteId(): Int = (registros.maxOfOrNull { it.id } ?: 0) + 1
    fun actualizar(registro: Registro) {
        val i = registros.indexOfFirst { it.id == registro.id }
        if (i >= 0) registros[i] = registro
    }
}