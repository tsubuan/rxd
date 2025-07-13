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

def cellValue(cell, evaluator) {
  def cellType = cell.cellType == CellType.FORMULA ? evaluator.evaluateFormulaCell(cell) : cell.cellType
  switch (cellType) {
    case CellType.STRING:
      return "'${escapeQuote(cell.richStringCellValue.string)}'"
    case CellType.NUMERIC:
      return (int)cell.numericCellValue
    case CellType.BOOLEAN:
      return cell.booleanCellValue
    case CellType.BLANK:
      return "null"
    default:
      return "null"
  }
}

def convertFile(file) {
  new FileInputStream(file).withStream { fis ->
    def workbook = new XSSFWorkbook(fis)
    def evaluator = workbook.creationHelper.createFormulaEvaluator()
    def schema = [:]
    workbook.each { sheet ->
      def tableName = sheet.sheetName
      if (tableName == '_schema') {
        def types = [:]
        def table = ''
        sheet.each { row ->
          def n = row.getCell(0).stringCellValue
          def c = row.getCell(1).stringCellValue
          def t = row.getCell(2).stringCellValue
          if (n != table) {
            if (table != '') {
              schema[table] = types
              types = [:]
            }
            types[c] = t
            table = n
          }
          schema[table] = types
        }
      } else {
        def columns = []
        sheet.eachWithIndex { row, index ->
          if (index == 0) {
            columns = row.collect { it.stringCellValue }
          } else {
            def values = [:]
            row.eachWithIndex { cell, i ->
              def c = columns[i]
              def v = cellValue(cell, evaluator)
              values[c] = v
            }
            def cols = columns.stream().filter { !it.startsWith('_') }.collect { "`${it}`" }.join(',')
            def vals = columns.stream().filter { !it.startsWith('_') }.collect { values[it] }.join(',')
            println "INSERT INTO `${tableName}` (${cols}) VALUES (${vals});"
          }
        }
      }
    }
  }
}

args.each {
  convertFile(it)
}