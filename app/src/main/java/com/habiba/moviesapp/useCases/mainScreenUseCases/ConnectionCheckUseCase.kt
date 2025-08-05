package com.habiba.moviesapp.useCases.mainScreenUseCases

import com.habiba.moviesapp.netwotkUtilities.NetworkCheckingInterface

// use case works with the interfaces for the domain layer , not deal with them directly



class ConnectionCheckUseCase(
    private val networkCheck: NetworkCheckingInterface
) {
    operator fun invoke(): Boolean {
        return networkCheck.isConnected()
    }

}

//class ConnectionCheckUseCase @Inject constructor(
//    private val networkCheck: NetworkCheckingInterface
//) {
//    operator fun invoke(): Boolean {
//        return networkCheck.isConnected()
//    }
//
//}