// Classe Carro com encapsulamento
class Carro(
    private var marca: String,
    private var modelo: String,
    private var ano: Int,
    private var velocidade: Int = 0
) {
    
    // Getters
    fun getMarca(): String = marca
    fun getModelo(): String = modelo
    fun getAno(): Int = ano
    fun getVelocidade(): Int = velocidade
    
    // Setters com validação
    fun setMarca(novaMarca: String) {
        if (novaMarca.isNotBlank()) {
            marca = novaMarca
        }
    }
    
    fun setModelo(novoModelo: String) {
        if (novoModelo.isNotBlank()) {
            modelo = novoModelo
        }
    }
    
    fun setAno(novoAno: Int) {
        if (novoAno > 1900) {
            ano = novoAno
        }
    }
    
    // Métodos para controlar velocidade
    fun acelerar(incremento: Int) {
        if (incremento > 0) {
            velocidade += incremento
            if (velocidade > 200) velocidade = 200 // Limite máximo
        }
    }
    
    fun frear(decremento: Int) {
        if (decremento > 0) {
            velocidade -= decremento
            if (velocidade < 0) velocidade = 0 // Não pode ser negativa
        }
    }
    
    // Método para exibir informações do carro
    fun exibirInfo(): String {
        return "Carro: $marca $modelo ($ano) - Velocidade: ${velocidade}km/h"
    }
}

fun main() {
    // Criando 3 instâncias de carros
    val carro1 = Carro("Toyota", "Corolla", 2022)
    val carro2 = Carro("Honda", "Civic", 2021)
    val carro3 = Carro("Volkswagen", "Golf", 2023)
    
    println("=== Informações iniciais dos carros ===")
    println(carro1.exibirInfo())
    println(carro2.exibirInfo())
    println(carro3.exibirInfo())
    
    println("\n=== Testando aceleração ===")
    carro1.acelerar(50)
    carro2.acelerar(80)
    carro3.acelerar(120)
    
    println(carro1.exibirInfo())
    println(carro2.exibirInfo())
    println(carro3.exibirInfo())
    
    println("\n=== Testando frenagem ===")
    carro1.frear(20)
    carro2.frear(30)
    carro3.frear(50)
    
    println(carro1.exibirInfo())
    println(carro2.exibirInfo())
    println(carro3.exibirInfo())
    
    println("\n=== Testando setters ===")
    carro1.setMarca("Nissan")
    carro1.setModelo("Sentra")
    
    println("Carro 1 após alterações: ${carro1.exibirInfo()}")
}