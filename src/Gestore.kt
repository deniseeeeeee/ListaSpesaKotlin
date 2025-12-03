import java.util.Scanner

fun main() {

    val scanner = Scanner(System.`in`)
    val lista = mutableListOf<Prodotto>()

    while (true) {
        println("\n--- MENU ---")
        println("1. Inserisci prodotto")
        println("2. Modifica prodotto")
        println("3. Elimina prodotto")
        println("4. Visualizza prodotto")
        println("0. Esci")
        print("Scelta: ")

        when (scanner.nextInt()) {
            1 -> {
                scanner.nextLine()
                print("Nome prodotto: ")
                val nome = scanner.nextLine()
                print("Quantità: ")
                val q = scanner.nextInt()

                lista.add(Prodotto(nome, q))
                println("Prodotto aggiunto!")
            }

            2 -> {
                if (lista.isEmpty()) {
                    println("Nessun prodotto da modificare.")
                } else {
                    println("Prodotti:")
                    for ((i, p) in lista.withIndex()) {
                        println("${i+1}. ${p.nome} (x${p.quantita})")
                    }

                    print("Quale vuoi modificare? ")
                    val index = scanner.nextInt() - 1
                    scanner.nextLine()

                    if (index in lista.indices) {
                        print("Nuovo nome: ")
                        val nuovoNome = scanner.nextLine()
                        print("Nuova quantità: ")
                        val nuovaQ = scanner.nextInt()

                        lista[index].nome = nuovoNome
                        lista[index].quantita = nuovaQ

                        println("Prodotto modificato!")
                    } else {
                        println("Scelta non valida.")
                    }
                }
            }

            3 -> {
                if (lista.isEmpty()) {
                    println("Nessun prodotto da eliminare.")
                } else {
                    println("Prodotti:")
                    for ((i, p) in lista.withIndex()) {
                        println("${i+1}. ${p.nome} (x${p.quantita})")
                    }

                    print("Quale vuoi eliminare? ")
                    val index = scanner.nextInt() - 1

                    if (index in lista.indices) {
                        lista.removeAt(index)
                        println("Prodotto eliminato!")
                    } else {
                        println("Scelta non valida.")
                    }
                }
            }

            4 -> {
                if(lista.isEmpty()) {
                    println("Nessun prodotto da visualizzare.")
                }else{
                    println("Prodotti:")
                    for((i, p) in lista.withIndex()) {
                        println("${i+1}. ${p.nome} (x${p.quantita})")
                    }
                }
            }

            0 -> {
                println("Uscita...")
                break
            }

            else -> println("Scelta non valida!")
        }
    }
}
