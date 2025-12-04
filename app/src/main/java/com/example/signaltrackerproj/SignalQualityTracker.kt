package com.example.signaltrackerproj


class SignalQualityTracker {
    // this list can only contain 10 signal strengths
    private val readings = ArrayDeque<Int>(10)

    // Used for adding readings to a Array Deque
    fun addReading(value:Int){

        // do initial check on value as soon as its entered
        if(value!in 0..100){
            println("Invalid signal strength")
            return
        }
        // add the values to the reading list as they come through
        readings.addLast(value)
        println(readings)

        // list can't go above 10
        if(readings.size> 10){
            readings.removeLast()
        }

    }

    fun getCurrentQuality(): SignalStrengthQuality {
        // if no elements/values added in ArrayDeque mark as Invalid Strength
        if (readings.isEmpty()){
            return SignalStrengthQuality.Invalid
        }

        // if not empty get the average
        return getQualityFromAverage(readings.average().toInt())
    }

    // This method will return Signal Strength quality based on average
    fun getQualityFromAverage(averageQuality: Int): SignalStrengthQuality{
        val determineQuality = when {
            averageQuality !in 0..100 -> SignalStrengthQuality.Invalid
            averageQuality >= 80 -> SignalStrengthQuality.Excellent
            averageQuality >= 60 -> SignalStrengthQuality.Good
            averageQuality >= 40 -> SignalStrengthQuality.Fair
            else -> SignalStrengthQuality.Poor // below 40
        }
        return determineQuality

    }

    // Bonus helpers
    fun getAverage(): Double = if (readings.isEmpty()) 0.0 else readings.average()
    fun getReadingCount() = readings.size


}

sealed class SignalStrengthQuality{
    data object Excellent: SignalStrengthQuality()
    data object Good: SignalStrengthQuality()
    data object Fair: SignalStrengthQuality()
    data object Poor: SignalStrengthQuality()
    data object Invalid: SignalStrengthQuality()
}