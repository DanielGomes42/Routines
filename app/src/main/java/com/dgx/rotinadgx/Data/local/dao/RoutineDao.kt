package com.dgx.rotinadgx.Data.local.dao

// @Dao informa ao Room que esta interface contém
// operações de acesso ao banco de dados.
import androidx.room3.Dao

// @Insert é usado para inserir registros em uma tabela.
import androidx.room3.Insert

// Define o que fazer caso exista conflito ao inserir um registro.
import androidx.room3.OnConflictStrategy

// @Query permite escrever comandos SQL.
import androidx.room3.Query

// Importamos a Entity que representa a tabela "routines".
import com.dgx.rotinadgx.Data.local.entity.RoutineEntity

// Flow permite observar alterações nos dados.
// Quando o banco mudar, podemos receber automaticamente
// a nova lista de rotinas.
import kotlinx.coroutines.flow.Flow


// ---------------------------------------------------------
// @Dao
// ---------------------------------------------------------
//
// DAO significa Data Access Object.
//
// Essa annotation diz para o Room:
//
// "Essa interface possui funções que acessam
// o banco de dados."
//
// O Room vai gerar automaticamente a implementação
// dessa interface.
//
// Nós NÃO precisamos fazer:
//
// class RoutineDaoImpl
//
// O Room fará isso para nós.
//
@Dao
interface RoutineDao {


    // =====================================================
    // INSERIR UMA ROTINA
    // =====================================================

    // @Insert significa que essa função realizará
    // um INSERT no banco.
    //
    // onConflict define o que acontece caso exista
    // algum conflito.
    //
    // REPLACE significa:
    // substitua o registro existente.
    @Insert(onConflict = OnConflictStrategy.REPLACE)

    // "suspend" significa que essa função pode ser executada
    // dentro de uma Coroutine.
    //
    // Operações de banco podem demorar.
    // Por isso não queremos bloquear a interface do aplicativo.
    //
    // Em Java você provavelmente estaria acostumado com
    // Thread, Executor, callback etc.
    //
    // Kotlin usa muito Coroutines para isso.
    suspend fun insertRoutine(

        // Recebemos uma RoutineEntity.
        //
        // Exemplo:
        //
        // RoutineEntity(
        //     title = "Academia",
        //     speechText = "Hora de treinar",
        //     hour = 18,
        //     minute = 30
        // )
        routine: RoutineEntity

    ): Long
    // ↑
    // A função retorna Long.
    //
    // Esse Long será o ID do registro inserido.
    //
    // Por exemplo:
    //
    // 1
    // 2
    // 3
    // 4
    //
    // Como nosso ID é autoGenerate,
    // o Room gera esse número.


    // =====================================================
    // BUSCAR TODAS AS ROTINAS
    // =====================================================

    // Aqui estamos escrevendo SQL.
    //
    // SELECT *
    // significa:
    // "pegue todas as colunas"
    //
    // FROM routines
    // significa:
    // "da tabela routines"
    //
    // ORDER BY hour, minute
    // significa:
    // "ordene primeiro pela hora e depois pelo minuto".
    //
    // Exemplo:
    //
    // 07:00 Academia
    // 08:30 Estudar inglês
    // 14:00 Trabalhar no projeto
    // 22:00 Ler
    @Query("SELECT * FROM routines ORDER BY hour, minute")

    fun getAllRoutines(): Flow<List<RoutineEntity>>
    //                       │    │
    //                       │    └── tipo de cada item
    //                       │
    //                       └── lista
    //
    // List<RoutineEntity>
    //
    // significa:
    // uma lista de rotinas.
    //
    // Flow<List<RoutineEntity>>
    //
    // significa:
    // um fluxo que pode emitir novas listas.
    //
    // Isso é muito interessante no Compose.
    //
    // Imagine:
    //
    // Banco:
    //
    // Academia
    // Inglês
    //
    // A Home mostra essas duas.
    //
    // Depois adicionamos:
    //
    // Estudar Kotlin
    //
    // O banco muda.
    //
    // O Flow pode emitir:
    //
    // Academia
    // Inglês
    // Estudar Kotlin
    //
    // E a interface pode atualizar automaticamente.


    // =====================================================
    // BUSCAR UMA ROTINA PELO ID
    // =====================================================

    // Estamos dizendo:
    //
    // SELECT *
    // pegue todas as colunas
    //
    // FROM routines
    // da tabela routines
    //
    // WHERE id = :id
    // onde o ID seja igual ao parâmetro recebido.
    //
    // LIMIT 1
    // queremos no máximo um resultado.
    @Query("SELECT * FROM routines WHERE id = :id LIMIT 1")

    suspend fun getRoutineById(

        // Esse valor será colocado no :id da Query.
        //
        // Se chamarmos:
        //
        // getRoutineById(5)
        //
        // conceitualmente teremos:
        //
        // SELECT *
        // FROM routines
        // WHERE id = 5
        // LIMIT 1
        id: Long

    ): RoutineEntity?
    //              ↑
    //
    // O "?" é MUITO importante em Kotlin.
    //
    // RoutineEntity
    //
    // significa:
    // obrigatoriamente existe uma RoutineEntity.
    //
    // RoutineEntity?
    //
    // significa:
    // pode existir OU pode ser null.
    //
    // Porque podemos procurar:
    //
    // getRoutineById(500)
    //
    // e talvez a rotina 500 não exista.
    //
    // Nesse caso recebemos:
    //
    // null


    // =====================================================
    // EXCLUIR UMA ROTINA
    // =====================================================

    // DELETE FROM routines
    //
    // significa:
    // delete da tabela routines
    //
    // WHERE id = :id
    //
    // significa:
    // somente o registro que possui esse ID.
    @Query("DELETE FROM routines WHERE id = :id")

    suspend fun deleteRoutine(

        // Recebe o ID da rotina que queremos excluir.
        id: Long

    )


    // =====================================================
    // ATIVAR / DESATIVAR UMA ROTINA
    // =====================================================

    // UPDATE routines
    //
    // significa:
    // atualize a tabela routines.
    //
    // SET isEnabled = :enabled
    //
    // significa:
    // altere a coluna isEnabled para o valor recebido.
    //
    // WHERE id = :id
    //
    // significa:
    // altere somente a rotina com esse ID.
    @Query(
        "UPDATE routines " +
                "SET isEnabled = :enabled " +
                "WHERE id = :id"
    )

    suspend fun updateEnabled(

        // ID da rotina que queremos alterar.
        id: Long,

        // Boolean possui dois valores:
        //
        // true  = rotina ativa
        // false = rotina desativada
        enabled: Boolean

    )
}