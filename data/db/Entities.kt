package data.db

import androidx.room.*

@Entity
data class MovimientoEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val fecha: String,
  val tipo: String,
  val categoria: String,
  val subcategoria: String?,
  val monto: Double,
  val moneda: String
)

@Dao
interface MovimientosDao {
  @Query("SELECT * FROM MovimientoEntity ORDER BY fecha DESC")
  suspend fun all(): List<MovimientoEntity>

  @Insert
  suspend fun insert(m: MovimientoEntity)
}

@Database(entities = [MovimientoEntity::class], version = 1)
abstract class AppDb: RoomDatabase() {
  abstract fun movimientos(): MovimientosDao
}
