import groovy.json.JsonSlurper
import groovy.json.JsonOutput

def sapPayload1 = '''
{
  "vendorName": "Global Tech",
  "vendorCountry": "Germany"
}
'''

def input = new JsonSlurper().parseText(sapPayload1)

def reltioPayload1 = [
    type: "configuration/entityTypes/Organization",

    attributes: [
        VendorName: [
            [
                value: input.vendorName
            ]
        ],

        VendorCountry: [
            [
                value: input.vendorCountry
            ]
        ]
    ]
]

println JsonOutput.prettyPrint(
    JsonOutput.toJson(reltioPayload1)
)