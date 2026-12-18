// Build failed
def hpi = new File(basedir, 'target/ban-acegi-security-fail-it.jar')
assert !hpi.exists()

// Because of banned imports
def log = new File(basedir, 'build.log')
assert log.text.contains('Use Spring Security (org.springframework.security.*) instead of Acegi Security (org.acegisecurity.*)')
assert log.text.contains('org.acegisecurity.Authentication')
assert log.text.contains('(Line: 3, Matched by: org.acegisecurity.**)')
return true
