package com.mycompany


import com.mycompany.sample.Block
import com.mycompany.sample.BlockRepository
import com.mycompany.sample.EventDateRangeData
import com.mycompany.sample.NightsData
import io.micronaut.context.event.StartupEvent
import io.micronaut.runtime.event.annotation.EventListener
import jakarta.inject.Inject
import jakarta.inject.Singleton
import groovy.util.logging.Slf4j

import java.time.LocalDate

@Slf4j
@Singleton
class TestStartupService {
    @Inject
    BlockRepository blockRepository

    @EventListener
    void onStartup(StartupEvent event) {
        generateBlockData()

        Optional<EventDateRangeData> dateRange = blockRepository.findMinMaxDatesByEventId("event-1")

        dateRange.ifPresent {
            log.info("Event 1 Date Range: Min - ${it.minDate}, Max - ${it.maxDate}")
        }
    }

    private void generateBlockData() {
        log.info("Generating test block data...")

        blockRepository.deleteAll()

        List<Block> blocksToSave = []

        // Event 1
        String event1 = "event-1"
        blocksToSave.add(createBlock(event1, 1, LocalDate.of(2024, 8, 1), 5))
        blocksToSave.add(createBlock(event1, 2, LocalDate.of(2024, 8, 3), 6))
        blocksToSave.add(createBlock(event1, 3, LocalDate.of(2024, 7, 29), 5))

        // Event 2
        String event2 = "event-2"
        blocksToSave.add(createBlock(event2, 1, LocalDate.of(2024, 9, 10), 6))
        blocksToSave.add(createBlock(event2, 2, LocalDate.of(2024, 9, 12), 7))

        blockRepository.saveAll(blocksToSave)

        log.info("Generated ${blocksToSave.size()} blocks.")
    }

    private Block createBlock(String eventId, int blockNum, LocalDate startDate, int numNights) {
        List<NightsData> nights = (0..<numNights).collect {
            new NightsData(date: startDate.plusDays(it))
        }

        return new Block(
                id: "${eventId}-block-${blockNum}",
                eventId: eventId,
                nights: nights
        )
    }
}
