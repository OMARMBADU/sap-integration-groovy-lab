import groovy.json.JsonSlurper
import groovy.json.JsonOutput

//Incoming SAP payload

def sapPayload = '''
{
  "customerId": "10045",
  "name": "ACME LTD",
  "country": "US"
}
'''

// Parse Json

def input = new JsonSlurper().parseText(sapPayload)

// Transform to Reltio Format

def reltioPayload = [
    type: "configuration/entityTypes/Organaization",

    attributes: [
        Name: [
            [
                value: input.name
            ]
        ],
        country: [
            [
                value: input.country
            ]
        ],
        customerId: [
            [
                value: input.customerId
            ]
        ]

    ] 
]
// Print formatted Json

println JsonOutput.prettyPrint(
    JsonOutput.toJson(reltioPayload)
)