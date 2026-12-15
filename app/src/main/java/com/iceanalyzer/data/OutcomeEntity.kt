package com.iceanalyzer.data
import androidx.room.Entity
import androidx.room.PrimaryKey
enum class LeafColor(val label: String, val hex: Long) {
    RED("Huge Reds", 0xFFE53935),
    BLUE("Lil Blues", 0xFF1E88E5),
    GREEN("Green", 0xFF43A047),
    YELLOW("Big Oranges", 0xFFFB8C00),
    PURPLE("Purple", 0xFF8E24AA)
}
@Entity(tableName = "outcomes")
data class OutcomeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val color: LeafColor,
    val timestamp: Long = System.currentTimeMillis()
)