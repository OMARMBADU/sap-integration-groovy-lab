import groovy.json.JsonOutput
import groovy.json.JsonSlurper

def apiUrl = new URL ("https://jsonplaceholder.typicode.com/posts")

// This is like a transformed vendor payload

def vendorPayload = [
    vendorId: "V10001",
    vendorName: "Global Tech GmbH",
    vendorCountry: "Germany",
    vendorStatus: "ACTIVE"
]

try {
     
    def connection = apiUrl.openConnection()
    connection.setRequestMethod("POST")
    connection.doOutput = true

    connection.setRequestProperty("Content-Type", "application/json")
    connection.setRequestProperty("Accept", "application/json")

    def requestBody = JsonOutput.toJson(vendorPayload)

    connection.outputStream.withWriter("UTF-8")  {writer ->
       writer.write(requestBody)

    }
    def responseCode = connection.responseCode
    def responseBody = connection.inputStream.text

    println "Response Code: ${responseCode}"
    println "responseBody:"

    def parsedResponse = new JsonSlurper().parseText(responseBody)

    println JsonOutput.prettyPrint(
        JsonOutput.toJson(parsedResponse)
    )


}catch (Exception e){
    println "API called Failed"
    println e.message
}