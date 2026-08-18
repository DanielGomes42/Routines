package com.dgx.rotinadgx.Data.repository

// DAO responsável por acessar diretamente a tabela de rotinas no Room.
import com.dgx.rotinadgx.Data.local.dao.RoutineDao

// Representa a rotina no banco de dados.
// Essa é a estrutura que o Room entende.
import com.dgx.rotinadgx.Data.local.entity.RoutineEntity

// Representa a rotina dentro das regras de negócio do aplicativo.
import com.dgx.rotinadgx.Domain.model.Routine

// É o contrato que criamos no Domain.
// Essa classe será responsável por implementar esse contrato.
import com.dgx.rotinadgx.Domain.repository.RoutineRepository

// Flow permite observar alterações no banco.
import kotlinx.coroutines.flow.Flow

// map permite transformar os dados emitidos pelo Flow.
import kotlinx.coroutines.flow.map


/*
 * RoutineRepositoryImpl
 *
 * "Impl" significa Implementation.
 *
 * Essa classe é a implementação real do RoutineRepository.
 *
 * O Domain disse:
 *
 * "Eu preciso salvar, buscar, excluir e atualizar rotinas."
 *
 * Agora o Data responde:
 *
 * "Eu vou fazer isso usando o Room."
 */
class RoutineRepositoryImpl(

    /*
     * Recebemos o RoutineDao pelo construtor.
     *
     * private:
     * somente esta classe pode acessar routineDao.
     *
     * val:
     * essa referência não será substituída depois.
     *
     * Mais para frente, quando colocarmos Hilt,
     * o próprio Hilt poderá fornecer esse DAO.
     */
    private val routineDao: RoutineDao

) : RoutineRepository {
    /*
     * ": RoutineRepository" significa:
     *
     * RoutineRepositoryImpl IMPLEMENTA RoutineRepository.
     *
     * É parecido com Java:
     *
     * class RoutineRepositoryImpl implements RoutineRepository
     */


    // =====================================================
    // SALVAR ROTINA
    // =====================================================

    /*
     * override:
     *
     * Essa função já foi declarada na interface
     * RoutineRepository.
     *
     * Agora estamos dizendo como ela realmente funciona.
     *
     *
     * suspend:
     *
     * Essa operação pode executar dentro de uma Coroutine.
     * Isso é importante porque estamos acessando banco.
     */
    override suspend fun insertRoutine(
        routine: Routine
    ): Long {

        /*
         * O Repository recebe:
         *
         * Routine
         *
         * que pertence ao Domain.
         *
         * Porém o DAO trabalha com:
         *
         * RoutineEntity
         *
         * Então precisamos converter:
         *
         * Routine
         *    ↓
         * toEntity()
         *    ↓
         * RoutineEntity
         */

        return routineDao.insertRoutine(
            routine.toEntity()
        )

        /*
         * insertRoutine() do DAO retorna o ID criado
         * pelo Room.
         *
         * Por isso retornamos Long.
         *
         * Exemplo:
         *
         * 1
         * 2
         * 3
         */
    }


    // =====================================================
    // BUSCAR TODAS AS ROTINAS
    // =====================================================

    override fun getAllRoutines(): Flow<List<Routine>> {

        /*
         * O DAO retorna:
         *
         * Flow<List<RoutineEntity>>
         *
         * Mas nosso Domain não deveria trabalhar
         * com RoutineEntity.
         *
         * O Domain trabalha com:
         *
         * Flow<List<Routine>>
         *
         * Portanto precisamos converter a lista.
         */

        return routineDao
            .getAllRoutines()

            /*
             * .map transforma aquilo que o Flow está emitindo.
             *
             * Imagine que o Room entregue:
             *
             * [
             *   RoutineEntity("Academia"),
             *   RoutineEntity("Inglês")
             * ]
             *
             * Vamos transformar em:
             *
             * [
             *   Routine("Academia"),
             *   Routine("Inglês")
             * ]
             */
            .map { list ->

                /*
                 * Agora estamos percorrendo cada item
                 * da lista.
                 */
                list.map { entity ->

                    /*
                     * Cada RoutineEntity é transformada
                     * em uma Routine do Domain.
                     */
                    entity.toDomain()
                }
            }
    }


    // =====================================================
    // BUSCAR UMA ROTINA PELO ID
    // =====================================================

    override suspend fun getRoutineById(
        id: Long
    ): Routine? {

        return routineDao

            // Pergunta ao banco se existe uma rotina com esse ID.
            .getRoutineById(id)

            /*
             * O DAO retorna:
             *
             * RoutineEntity?
             *
             * O ? significa que pode ser null.
             *
             * Por exemplo, podemos procurar ID 500
             * e essa rotina não existir.
             *
             *
             * ?. significa:
             *
             * "Se não for null, execute toDomain()."
             *
             * Se for null, continue retornando null.
             */
            ?.toDomain()
    }


    // =====================================================
    // EXCLUIR ROTINA
    // =====================================================

    override suspend fun deleteRoutine(
        id: Long
    ) {

        /*
         * Aqui não precisamos converter nada.
         *
         * O DAO só precisa saber o ID.
         *
         * Exemplo:
         *
         * deleteRoutine(10)
         *
         * ↓
         *
         * DELETE FROM routines
         * WHERE id = 10
         */
        routineDao.deleteRoutine(id)
    }


    // =====================================================
    // ATIVAR OU DESATIVAR UMA ROTINA
    // =====================================================

    override suspend fun updateEnabled(
        id: Long,
        enabled: Boolean
    ) {

        /*
         * Passamos para o DAO:
         *
         * qual rotina queremos alterar
         * +
         * qual será o novo estado.
         *
         *
         * Exemplo:
         *
         * id = 3
         * enabled = false
         *
         * significa:
         *
         * "Desative a rotina número 3."
         */
        routineDao.updateEnabled(
            id = id,
            enabled = enabled
        )
    }
}


// =========================================================
// CONVERSOR: DOMAIN → DATABASE
// =========================================================

/*
 * Essa é uma Extension Function do Kotlin.
 *
 * Estamos adicionando uma função chamada:
 *
 * toEntity()
 *
 * ao tipo Routine.
 *
 * Por isso conseguimos fazer:
 *
 * routine.toEntity()
 */
private fun Routine.toEntity(): RoutineEntity {

    /*
     * Pegamos os dados da Routine do Domain
     * e criamos uma RoutineEntity para o Room.
     */

    return RoutineEntity(
        id = id,
        title = title,
        speechText = speechText,
        hour = hour,
        minute = minute,
        isEnabled = isEnabled
    )
}


// =========================================================
// CONVERSOR: DATABASE → DOMAIN
// =========================================================

/*
 * Fazemos agora o caminho contrário.
 *
 * RoutineEntity
 *      ↓
 * Routine
 *
 *
 * Por isso conseguimos escrever:
 *
 * entity.toDomain()
 */
private fun RoutineEntity.toDomain(): Routine {

    return Routine(
        id = id,
        title = title,
        speechText = speechText,
        hour = hour,
        minute = minute,
        isEnabled = isEnabled
    )
}