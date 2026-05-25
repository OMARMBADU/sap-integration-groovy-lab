import groovy.json.JsonOutput

def xmlFile = new File ("vendor.xml")

def vendors = new XmlSlurper().parse(xmlFile)

vendors.vendor.each { vendor ->

    def vendorMap = [

        vendorId: vendor.vendorId.text(),
        vendorName: vendor.vendorName.text(),
        country: vendor.country.text(),
        status: vendor.status.text()
    ]

    println vendorMap
}