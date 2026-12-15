package com.iceanalyzer.engine
import com.iceanalyzer.data.LeafColor
class MarkovEngine(private val order: Int = 2) {
    private var matrix: Map<String, DoubleArray> = emptyMap()
    fun train(history: List<LeafColor>) {
        if (history.size <= order) { matrix = emptyMap(); return }
        val counts = mutableMapOf<String, IntArray>()
        for (i in order until history.size) {
            val state = stateKey(history, i)
            counts.getOrPut(state) { IntArray(5) }[history[i].ordinal]++
        }
        matrix = counts.mapValues { (_, arr) ->
            val total = arr.sum().toDouble().coerceAtLeast(1.0)
            DoubleArray(5) { arr[it] / total }
        }
    }
    fun predict(history: List<LeafColor>): DoubleArray {
        if (history.size < order) return DoubleArray(5) { 0.2 }
        return matrix[stateKey(history, history.size)] ?: DoubleArray(5) { 0.2 }
    }
    private fun stateKey(history: List<LeafColor>, index: Int): String =
        (index - order until index).joinToString("") { history[it].ordinal.toString() }
}