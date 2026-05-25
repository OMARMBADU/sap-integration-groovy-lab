import groovy.json.JsonSlurper

def sapPayload2 = '''
{
  "vendorName": "Global Tech",
  "vendorCountry": "",
  "nai": "tai"
}
'''

def input = new JsonSlurper().parseText(sapPayload2)

//validation error list

def errors = []

// Mandatory validation 

if (!input.vendorName){
    errors.add("vendorName is mandatory")
}

if (!input.vendorCountry){
    errors.add("vendorCountry is mandatory")
}

//Final decision

if (errors){
    println "Validation Failed"

    errors.each {
        println "ERROR: ${it}"
    }
}
else {
    println "Payload Valid"
}