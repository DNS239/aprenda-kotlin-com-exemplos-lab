enum class Nivel { BASICO, INTERMEDIARIO, DIFICIL }

class Usuario(val nome: String)

data class ConteudoEducacional(var nome: String, val duracao: Int = 60)

data class Formacao(val nome: String, var conteudos: List<ConteudoEducacional>) {

    val inscritos = mutableListOf<Usuario>()
    
    fun matricular(usuario: Usuario) {
        inscritos.add(usuario)
        println("Usuário ${usuario.nome} matriculado na formação $nome.")
    }
}

fun main() {
    // Criando conteúdos
    val kotlinBasico = ConteudoEducacional("Introdução ao Kotlin", 90)
    val poo = ConteudoEducacional("Programação Orientada a Objetos", 120)

    // Criando formação
    val formacaoKotlin = Formacao("Formação Kotlin Developer", listOf(kotlinBasico, poo))

    // Criando usuários
    val usuario1 = Usuario("Maria")
    val usuario2 = Usuario("João")

    // Simulando matrículas
    formacaoKotlin.matricular(usuario1)
    formacaoKotlin.matricular(usuario2)

    // Exibindo inscritos
    println("\nInscritos na formação:")
    formacaoKotlin.inscritos.forEach { println("- ${it.nome}") }

    // Exibindo conteúdos
    println("\nConteúdos da formação:")
    formacaoKotlin.conteudos.forEach {
        println("- ${it.nome} (${it.duracao} minutos)")
    }
}
