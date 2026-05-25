def file = new File ("vendor_master_training_dirty.csv")

file.eachLine { line ->
     println line
}