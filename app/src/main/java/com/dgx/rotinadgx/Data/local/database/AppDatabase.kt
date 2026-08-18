
package com.dgx.rotinadgx.Data.local.database

// @Database diz ao Room:
// "essa classe representa o banco de dados do aplicativo"
import androidx.room3.Database

// RoomDatabase é a classe base que todo banco Room precisa herdar.
import androidx.room3.RoomDatabase

// Importamos o DAO que criamos.
// É através dele que vamos acessar a tabela de rotinas.
import com.dgx.rotinadgx.Data.local.dao.RoutineDao

// Importamos a Entity da rotina.
// Ela representa a tabela "routines".
import com.dgx.rotinadgx.Data.local.entity.RoutineEntity


// ---------------------------------------------------------
// @Database
// ---------------------------------------------------------
//
// Aqui estamos configurando o banco.
//
// entities:
// lista de tabelas que fazem parte do banco.
//
// No momento temos somente:
//
// RoutineEntity
//
// Mais pra frente teremos outras:
//
// GoalEntity
// RoutineExecutionEntity
// UserPreferencesEntity, etc.
//
// version:
// versão atual do banco.
//
// Começamos com 1.
//
// Quando no futuro mudarmos a estrutura do banco,
// por exemplo adicionando uma nova coluna,
// provavelmente aumentaremos para:
//
// version = 2
//
@Database(
    entities = [
        RoutineEntity::class
    ],
    version = 1,
    exportSchema = false
)

// ---------------------------------------------------------
// abstract class AppDatabase
// ---------------------------------------------------------
//
// Essa classe representa o banco de dados.
//
// Ela precisa herdar de:
//
// RoomDatabase()
//
// O Room vai gerar automaticamente a implementação
// concreta dessa classe durante a compilação.
//
abstract class AppDatabase : RoomDatabase() {


    // -----------------------------------------------------
    // routineDao()
    // -----------------------------------------------------
    //
    // Essa função fornece acesso ao RoutineDao.
    //
    // Nós NÃO fazemos:
    //
    // RoutineDao()
    //
    // porque RoutineDao é uma interface.
    //
    // O Room gera a implementação dela.
    //
    // Então depois poderemos fazer algo assim:
    //
    // database.routineDao()
    //
    // e teremos acesso a:
    //
    // insertRoutine()
    // getAllRoutines()
    // getRoutineById()
    // deleteRoutine()
    // updateEnabled()
    //
    abstract fun routineDao(): RoutineDao
}