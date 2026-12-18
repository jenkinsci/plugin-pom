// Build passes
def hpi = new File(basedir, 'target/ban-acegi-security-pass-it.jar')
assert hpi.exists()

def log = new File(basedir, 'build.log')
assert !log.text.contains('Use Spring Security (org.springframework.security.*) instead of Acegi Security (org.acegisecurity.*)')
return true
