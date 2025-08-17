package com.mycompany.sample

import groovy.transform.CompileStatic
import io.micronaut.data.mongodb.annotation.MongoAggregateQuery
import io.micronaut.data.mongodb.annotation.MongoRepository
import io.micronaut.data.repository.CrudRepository

@CompileStatic
@MongoRepository
interface BlockRepository extends CrudRepository<Block, String> {

    @MongoAggregateQuery("""
    [
        {
            \$match: {
                eventId: :eventId
            }
        },
        {
            \$unwind: "\$nights"
        },
        {
            \$group: {
                _id: "\$eventId",
                minDate: { \$min: "\$nights.date" },
                maxDate: { \$max: "\$nights.date" }
            }
        },
        {
            \$project: {
                _id: 0,
                minDate: 1,
                maxDate: 1
            }
        }
    ]
    """)
    Optional<EventDateRangeData> findMinMaxDatesByEventId(String eventId)

}