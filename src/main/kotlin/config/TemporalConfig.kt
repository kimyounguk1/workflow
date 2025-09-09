package org.example.config

import io.temporal.client.WorkflowClient
import io.temporal.client.WorkflowClientOptions
import io.temporal.serviceclient.WorkflowServiceStubs
import io.temporal.serviceclient.WorkflowServiceStubsOptions
import io.temporal.worker.Worker
import io.temporal.worker.WorkerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class TemporalConfig {
    @Value("\${temporal.connection.target}")
    private lateinit var temporalTarget: String

    //논리적 이름
    @Value("\${temporal.namespace}")
    private lateinit var temporalNamespace: String

    //큐를 기준으로 원크플로우를 실행
    companion object{
        const val FINANCIAL_TASK_QUEUE = "FINANCIAL_TASK_QUEUE"
    }

    @Bean //연결 객체 다양한 옵션도 설정 가능 (서버 주소, 네임스페이스, RPC timeout, TLS)
    fun workflowServiceStubs() : WorkflowServiceStubs{
        return WorkflowServiceStubs.newServiceStubs(
            WorkflowServiceStubsOptions.newBuilder()
                .setTarget(temporalTarget) //워크플로우 이름
                .build()
        )
    }

//    workflowClient → 워크플로우 시작 요청용
//
//    workerFactory → Worker 생성/관리용
//
//    financialWorker → 실제 Task Queue 구독 및 워크플로우 실행

    //서버에 워크플로우 실행/신호/쿼리 요청
    @Bean
    fun workflowClient(workflowServiceStubs : WorkflowServiceStubs) : WorkflowClient {
        return WorkflowClient.newInstance(
            workflowServiceStubs,
            WorkflowClientOptions.newBuilder()
                .setNamespace(temporalNamespace)
                .build()
        )
    }
    //Worker 생성/관리
    @Bean
    fun workFactory(workClient: WorkflowClient) : WorkerFactory {
        val factory = WorkerFactory.newInstance(workClient)
        return factory
    }
    //Task Queue 구독 → 실제 워크플로우/액티비티 실행
    @Bean
    fun financialWorker(workerFactory : WorkerFactory) : Worker{
        return workerFactory.newWorker(FINANCIAL_TASK_QUEUE)
    }
}