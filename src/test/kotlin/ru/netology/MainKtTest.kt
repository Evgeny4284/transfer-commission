package ru.netology

import org.junit.Assert.assertEquals
import org.junit.Test

class MainKtTest {

    @Test
    fun calculateCommission_mastercardShouldNotAddCommission() {
        // arrange
        val previousTransfers = 1_000
        val amount = 1_000

        // act
        val result = calculateCommission(
            cardType = "Mastercard",
            previousMonthTransfers = previousTransfers,
            transferAmount = amount
        )

        // assert
        assertEquals(0, result)
    }

    @Test
    fun calculateCommission_maestroShouldNotAddCommissionAtLowerLimit() {
        val result = calculateCommission(
            cardType = "Maestro",
            transferAmount = 300
        )

        assertEquals(0, result)
    }

    @Test
    fun calculateCommission_mastercardShouldNotAddCommissionAtUpperLimit() {
        val result = calculateCommission(
            cardType = "Mastercard",
            transferAmount = 75_000
        )

        assertEquals(0, result)
    }

    @Test
    fun calculateCommission_mastercardShouldAddCommissionBelowPromotion() {
        val result = calculateCommission(
            cardType = "Mastercard",
            transferAmount = 299
        )

        assertEquals(21, result)
    }

    @Test
    fun calculateCommission_maestroShouldAddCommissionAboveMonthlyLimit() {
        val result = calculateCommission(
            cardType = "Maestro",
            previousMonthTransfers = 75_000,
            transferAmount = 1_000
        )

        assertEquals(26, result)
    }

    @Test
    fun calculateCommission_visaShouldApplyMinimumCommission() {
        val result = calculateCommission(
            cardType = "Visa",
            transferAmount = 1_000
        )

        assertEquals(35, result)
    }

    @Test
    fun calculateCommission_mirShouldCalculatePercentageCommission() {
        val result = calculateCommission(
            cardType = "Мир",
            transferAmount = 10_000
        )

        assertEquals(75, result)
    }

    @Test
    fun calculateCommission_vkPayShouldNotAddCommission() {
        val result = calculateCommission(
            transferAmount = 10_000
        )

        assertEquals(0, result)
    }

    @Test(expected = IllegalArgumentException::class)
    fun calculateCommission_unknownCardShouldThrowException() {
        calculateCommission(
            cardType = "Unknown",
            transferAmount = 1_000
        )
    }
}