package com.example.myapplication.work_space

import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun coroutine() {
    runBlocking {
        val job: Job = launch {
            delay(1000)
            println("Job done")
        }
        val done = job.join()
        println("done $done")
        val deferred = async {
            delay(1000)
            println("✅ Task 2 calculating result...")
            "Hello from Task 2"
        }

        println("⏳ Waiting for Task 2 result...")
        val result = deferred.await() // waits and gets result
        println("🎉 Got result: $result")
    }
}