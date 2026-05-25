
import groovy.json.JsonSlurper

def url = "https://jsonplaceholder.typicode.com/posts/2"

def response = url.toURL().text

def json = new JsonSlurper().parseText(response)

println json.body
println json.title