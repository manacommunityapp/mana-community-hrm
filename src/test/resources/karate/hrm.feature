Feature: HRM microservice attendance and organization API verification

  Background:
    * url baseUrl

  Scenario: Unauthenticated HRM requests fail and authenticated callers query attendance
    * configure headers = null
    Given path '/api/v1/hr/organizations'
    When method GET
    Then match [401, 403] contains responseStatus

    Given path '/api/v1/hr/organizations'
    And header Authorization = 'Bearer ' + adminToken
    When method GET
    Then status 200

    # Negative: missing required orgId parameter on attendance check fails 400
    Given path '/api/v1/hr/attendance/my'
    And header Authorization = 'Bearer ' + residentToken
    When method GET
    Then status 400
