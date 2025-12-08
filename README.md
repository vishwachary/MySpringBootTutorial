on including the following configuration in yml file

management:
  endpoints:
    web:
      exposure:
        include: "*"

Exposing 14 endpoints beneath base path '/actuator'
