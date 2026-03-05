fun main(){
    println("veuillez entrer votre age :")
    var age = readln().toInt()
    println("Veuillez entrer votre niveau :")
    var niveau = readln().toInt()
    while(niveau <1 || niveau > 100){
        println("le niveau doit etre compris entre 1 et 100")
        println("Veuillez entrer votre niveau :")
         niveau = readln().toInt()
    }
    println("Veuillez entrer votre ping :")
    var pings = readln().toInt()
    println("Avez vous un passesport ?(oui ou non):")
    var reponse = readln().toString()
    while(reponse !="oui" && reponse !="non"){
        println("La reponse n'est pas corrct ")
        println("Avez vous un passesport ?(oui ou non):")
        reponse = readln().toString()
    }
    if((age >=13 && age>18) && niveau>=80)
    {
        if(pings <60 || niveau>90)
        {
            if(reponse =="oui")
            {
                println("Inscription Validé ! preparer vous pour le tournoi")
            }
            else
            {
                println("Vous ne pouvez pas participé car il vous manque un passesport")
            }
        }
        else
        {
            println("Votre ping ou votre niveau est en en dessous de la moyenne demander")
        }
    }
    else
    {
        println("Vous n'avez pas l'age requis pour participer a la competion")
    }
}