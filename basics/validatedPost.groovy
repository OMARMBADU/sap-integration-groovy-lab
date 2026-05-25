import groovy.json.JsonOutput
import groovy.json.JsonSlurper

//incoming vendor payload

def vendorPayload = [
    vendorId: "V10001",
    vendorName: "Global Tech GmbH",
    vendorCountry: "Germany",
    vendorStatus: "ACTIVE",
    email: "ap@globaltech.de"
]

// validation errors

def errors = []

// Mandatory validation

if (!vendorPayload.vendorId){
    errors.add("vendor id is mandatory")
}

if (!vendorPayload.vendorName){
    errors.add("vendor name is mandatory")
}

// allowed countries

def allowedCountries = [
    "Germany",
    "France",
    "USA",
    "Japan"
]

if (!allowedCountries.contains(vendorPayload.vendorCountry)){
    errors.add(
        "Unsupported country: ${vendorPayload.vendorCountry}"
    )
}
//allowed status 

def allowedStatuses = [
    "ACTIVE",
    "INACTIVE"
]

if (!allowedStatuses.contains (vendorPayload.vendorStatus)){
    errors.add (
        "Invalid vendor status: ${vendorPayload.vendorStatus}"
    )
}
//Email Validation

if (!vendorPayload.email ==~ /^[A-Za-z0-9+_.-]+@(.+)$/){
    errors.add("Invalid email format")
}

//Final Validation decision

if (errors){
    println "Validation Failed"

    errors.each {
        println "ERROR: ${it}"
    }
    return
}

//API call

try {
    def apiUrl = new URL (
        "https://jsonplaceholder.typicode.com/posts"
    )
    def connection = apiUrl.openConnection()
    
    connection.setRequestMethod("POST")

    connection.doOutput = true

    connection.setRequestProperty(
        "Content-Type",
        "application/json"
    )

    connection.setRequestProperty(
        "Accept",
        "application/json"
    )

    //Convert payload to Json

    def requestBody = JsonOutput.toJson(vendorPayload)

    //Send request
    
    connection.outputStream.withWriter("UTF-8"){ writer ->
         writer.write(requestBody)

    }
    // Read Response
    def responseCode = connection.responseCode

    def responseBody = connection.inputStream.text

    println "API Call successful"

    println "Response Code: ${responseCode}"

    def parsedResponse = 
       new JsonSlurper().parseText(responseBody)

       println JsonOutput.prettyPrint(
        JsonOutput.toJson(parsedResponse)
       )

}

catch (Exception e){
    println "API CALL FAILED"

    println e.message
}