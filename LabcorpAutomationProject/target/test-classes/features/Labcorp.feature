
Feature: Labcorp Careers Validation

Scenario: Validate QA Compliance Auditor Job
 Given user opens Labcorp website
 When user navigates to Careers
 And user searches for QA Compliance Auditor
 And user opens the QA Compliance Auditor job
 Then verify job title location and job id
 And verify additional job details
 When user clicks Apply Now
 Then verify apply page details
 And user returns to Careers Home
