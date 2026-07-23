# Vulnerable Demo Application

A Java Maven application with intentional vulnerabilities for testing the AI-Powered Security Vulnerability Scanner.

## Vulnerabilities

This demo application intentionally includes the following known vulnerabilities:

### 1. Apache Log4j RCE (CVE-2021-44228)
- **Component**: log4j-core 2.14.1, log4j-api 2.14.1
- **Severity**: CRITICAL
- **Description**: Remote Code Execution via JNDI injection in log messages
- **Fixed Version**: 2.17.0 or later

### 2. Apache Commons Collections (CVE-2015-6420)
- **Component**: commons-collections 3.2.1
- **Severity**: HIGH
- **Description**: Serialization gadget chain for arbitrary code execution
- **Fixed Version**: 3.2.2 or use version 4.0+

### 3. PostgreSQL JDBC Driver (CVE-2022-21724)
- **Component**: postgresql 42.2.24
- **Severity**: HIGH
- **Description**: SSRF vulnerability in JDBC driver
- **Fixed Version**: 42.2.27 or later

### 4. Netty Codec HTTP (CVE-2021-21235)
- **Component**: netty-codec-http 4.1.60.Final
- **Severity**: MEDIUM
- **Description**: Vulnerability in HTTP request parsing
- **Fixed Version**: 4.1.65.Final or later

## Building

```bash
mvn clean package
```

## Fixed Version (pom-fixed.xml)

To test the scanner with a fixed version, use `pom-fixed.xml` which contains updated dependency versions without known CVEs.

```bash
mvn -f pom-fixed.xml clean package
```

## Scanning

To scan this application for vulnerabilities:

```bash
jfrog xray scan /path/to/demo-app
```

The scanner should detect all four vulnerabilities listed above.

## Testing Workflow

1. Scan the original `pom.xml` → Detects 4+ vulnerabilities
2. Generate fixes using AI service
3. Apply fixes from `pom-fixed.xml`
4. Re-scan → Should show zero or significantly fewer vulnerabilities
5. Compare results to verify remediation effectiveness
