package com.mycompany.sample

import groovy.transform.CompileStatic
import io.micronaut.core.annotation.Introspected
import io.micronaut.data.annotation.Id
import io.micronaut.data.annotation.MappedEntity
import io.micronaut.serde.annotation.Serdeable

@CompileStatic
@MappedEntity
@Serdeable
@Introspected
class Block {

    @Id
    String id

    String eventId

    List<NightsData> nights
}