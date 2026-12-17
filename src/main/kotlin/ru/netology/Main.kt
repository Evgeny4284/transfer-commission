package ru.netology

fun main() {
    val transferAmount = 10_000
    val commission = calculateCommission(
        cardType = "Visa",
        transferAmount = transferAmount
    )
    println("Комиссия за перевод $transferAmount руб.: $commission руб.")
}

fun calculateCommission(
    cardType: String = "VK Pay",
    previousMonthTransfers: Int = 0,
    transferAmount: Int
): Int {
    if (cardType == "Mastercard" || cardType == "Maestro") {
        val monthTotal = previousMonthTransfers + transferAmount
        return if (monthTotal in 300..75_000) {
            0
        } else {
            (transferAmount * 0.006 + 20).toInt()
        }
    }

    if (cardType == "Visa" || cardType == "Мир") {
        val commission = (transferAmount * 0.0075).toInt()
        return if (commission < 35) {
            35
        } else {
            commission
        }
    }

    if (cardType == "VK Pay") {
        return 0
    }

    throw IllegalArgumentException("Неизвестный тип карты")
}