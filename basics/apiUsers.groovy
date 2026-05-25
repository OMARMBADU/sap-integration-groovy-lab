import groovy.json.JsonSlurper

def apiUrl = "https://jsonplaceholder.typicode.com/users"

try {
    def responseText = apiUrl.toURL().text

    def users = new JsonSlurper().parseText(responseText)

    users.each { user ->
      println "Name: $user{user.name}"
      println "Email: $user{user.Email}"
      println "Company: $user{user.company.name}"
      println "City: $user{user.address.city}"
      println "-------------"

    }
} catch (Exception e){
    println "API failed"
    println e.message
}