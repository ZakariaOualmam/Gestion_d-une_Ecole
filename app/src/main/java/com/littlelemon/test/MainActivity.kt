package com.littlelemon.test

open class Personne(
    val nom: String,
    val age: Int
){
    open fun presentation(){
        println("Salam, ana ${nom} w 3ndi ${age} snin")
    }
}

class Etudiant(nom: String, age: Int, val niveau: String): Personne(nom, age), Sportif{
    override fun presentation(){
        println("Salam, ana ${nom}, 3ndi ${age} snin w kanqra ${niveau}")
    }
    override fun jouerSport(){
        println("Kanl3ab football")
    }
}

class Professeur(nom: String, age: Int, val matiere : String): Personne(nom, age), Sportif{
    override fun presentation(){
        println("Salam, ana ${nom}, kan3lm ${matiere}")
    }

    override fun jouerSport() {
        println("Kanl3ab tennis")
    }
}

interface Sportif {
    fun jouerSport()
}



class Voiture(
    val marque: String,
    var vitesse: Int
){
    init{
        println("Voiture ${marque} tskhdo l ${vitesse} km/h")
    }
    fun accelerer(increment: Int){
        vitesse+= increment
        println("nouvelle vitesse: ${vitesse}")
    }
}


class CompteBancaire(
    private var solde: Double
){
    fun deposer(montant:Double){
        solde+= montant
        println("flosk dazo")
    }
    fun retirer(montant: Double){
        if (solde >= montant){
            solde-=montant
            println("floss tsaifto")
        }else{
            println("had montant li dkhlti ma3ndkch f acc dialk")
        }
    }
    fun afficherSolde(){
        println("Solde dialk : ${solde}")
    }
}


fun main(){
    val E1 = Etudiant("zakaria", 20,"bac+2")
    val E2 = Etudiant("Marwa", 19,"bac+2")

    val P1 = Professeur("Khalid", 31, "dev")

    val listPersonne : List<Personne> = listOf(E1, E2, P1)
    listPersonne.forEach { it.presentation() }
    val listSportif : List<Sportif> = listOf(E1, E2, P1)
    listSportif.forEach { it.jouerSport() }

    val V1 = Voiture("Bmw2025", 0)
    val V2 = Voiture("Bmw2000", 2)
    V1.accelerer(2)
    V2.accelerer(4)

    val C1 = CompteBancaire(300.0)
    val C2 = CompteBancaire(0.0)

    C1.afficherSolde()
    C1.deposer(100.0)
    C1.retirer(250.0)
    C1.afficherSolde()

    C2.afficherSolde()
    C2.deposer(100.0)
    C2.retirer(250.0)
    C2.afficherSolde()

}