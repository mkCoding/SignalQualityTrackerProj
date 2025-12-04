package com.example.signaltrackerproj
//Problem: "Design a SignalQualityTracker that:


// Receives signal strength values (0-100) every few seconds
// Keeps track of the last 10 readings to calculate an average
// Categorizes quality as: Excellent (80+), Good (60-79), Fair (40-59), Poor (<40)
// typealiasNotifies observers when the quality category changes


/*
Pseudo code
use datastructure: last 10 signals reading • fixed size • ArrayDqueu...ensuring recent 10 samples are retainined
addReading (value:Int)«
* - validates 0-108 input range
- add new reading
- compute avarage
* - categoriae avrage signal strength in one of 4 categories
* // use stateflow, if values changes and emit updated
*/
fun main() {
        val tracker = SignalQualityTracker()

    // if its api call it can be passed in from viewModel and every 10 seconds new number is added

        // Just add 12 random-ish values between 0 and 100
        repeat(12) { tracker.addReading((20..100).random()) }

        println("After 12 readings:")
        println("Average of last 10 → ${tracker.getAverage().toInt()}")
        println("Current quality    → ${tracker.getCurrentQuality()}")

}