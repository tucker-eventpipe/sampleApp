package com.mycompany.sample

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.serde.annotation.Serdeable

import java.time.LocalDate

@CompileStatic
@Serdeable
@Introspected
class EventDateRangeData {
    LocalDate minDate
    LocalDate maxDate
}
