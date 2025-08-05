package com.habiba.moviesapp.networkUtilities

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.habiba.moviesapp.netwotkUtilities.NetworkCheckingInterface
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

// by koin :
class NetworkCheckingImplement(
    private val context: Context
) : NetworkCheckingInterface {

    override fun isConnected(): Boolean {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        // is there network connection ?
        val network = connectivityManager.activeNetwork ?: return false

        //is the network connection has capabilities or not
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false

        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) &&
                (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR))
    }
}





// by hilt
//class NetworkCheckingImplement @Inject constructor(
//    @ApplicationContext private val context: Context
//) : NetworkCheckingInterface {
//
//    override fun isConnected(): Boolean {
//        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
//
//        // is there network connection ?
//        val network = connectivityManager.activeNetwork ?: return false
//
//        //is the network connection has capabilities or not
//        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
//
//        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
//                capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) &&
//                (capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
//                        capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR))
//    }
//}
