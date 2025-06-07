@Grapes([
  @Grab(group='org.apache.poi', module='poi', version='5.4.1'),
  @Grab(group='org.apache.poi', module='poi-ooxml', version='5.4.1'),
  @Grab(group='org.apache.poi', module='poi-ooxml-full', version='5.4.1'),
  @Grab(group='org.apache.logging.log4j', module='log4j-core', version='2.24.3'),
  @GrabConfig(systemClassLoader = true)
])
import org.apache.poi.ss.usermodel.*
import org.apache.poi.xssf.usermodel.XSSFWorkbook

def escapeQuote(str) {
  return str.replaceAll(/'/, "''")
}

def cellValue(cell) {
  switch (cell.cellType) {
    case CellType.STRING:
      return "'${escapeQuote(cell.richStringCellValue.string)}'"
    case CellType.NUMERIC:
      return (int)cell.numericCellValue
    case CellType.BOOLEAN:
      return cell.booleanCellValue
    case CellType.FORMULA:
      return cell.cellFormula
    case CellType.BLANK:
      return "null"
    default:
      return "null"
  }
}

def convertFile(file) {
  new FileInputStream(file).withStream { fis ->
    def workbook = new XSSFWorkbook(fis)
    workbook.each { sheet ->
      def tableName = sheet.sheetName
      sheet.eachWithIndex { row, index ->
        def colummns = ""
          if (index == 0) {
            columns = row.collect { cell ->
              return "`${cell.stringCellValue}`"
            }.join(",")
          } else {
            def values = row.collect { cell ->
              return cellValue(cell)
            }.join(",")
            println "INSERT INTO `${tableName}` (${columns}) VALUES (${values});"
          }
        }
    }
  }
}

args.each {
  convertFile(it)
}