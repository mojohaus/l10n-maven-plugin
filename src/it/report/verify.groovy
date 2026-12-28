// report file exist
def report = new File(basedir, "target/site/l10n-status.html")
assert report.exists()

def reportBody = report.text

// simple assertion for content in report
assert reportBody.contains('L10n Status')
assert reportBody.contains('test.properties')
assert reportBody.contains('en - English')
assert reportBody.contains('de - German')

assert reportBody.contains('M:</td><td><b>2</b>')
assert reportBody.contains('E:</td><td><b>1</b>')
assert reportBody.contains('NT:</td><td><b>1</b>')
assert reportBody.contains('<b>1</b><br />(25&nbsp;%)')
assert reportBody.contains('<tr><td>missing.a</td></tr><tr><td>missing.z</td></tr>')
assert reportBody.contains('<tr><td>extra</td></tr>')
assert reportBody.contains('<tr><td>unchanged</td><td>"Same"</td></tr>')
