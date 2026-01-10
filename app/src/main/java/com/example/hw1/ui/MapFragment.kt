package com.example.hw1.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentContainerView
import com.example.hw1.R
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng

class MapFragment : Fragment(), OnMapReadyCallback {


    private lateinit var map_FRG_mapContainer: FragmentContainerView

    private var googleMap: GoogleMap? = null
    private var targetLat: Double? = null
    private var targetLon: Double? = null


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val v: View =  inflater.inflate(R.layout.fragment_map, container, false)
        findViews(v)
        return v
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        targetLat = arguments?.getDouble("lat")
        targetLon = arguments?.getDouble("lon")

        val mapFragment =
            childFragmentManager.findFragmentById(R.id.map_FRG_mapContainer)
                    as? SupportMapFragment

        mapFragment?.getMapAsync(this)
    }

    private fun findViews(v: View) {
        map_FRG_mapContainer = v.findViewById(R.id.map_FRG_mapContainer)
    }

    fun zoom(lat: Double, lon: Double) {
            val target = LatLng(lat, lon)
            googleMap?.animateCamera(
                CameraUpdateFactory.newLatLngZoom(target, 15f)
            )
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        if (targetLat != null && targetLon != null) {
            zoom(targetLat!!, targetLon!!)
        }
    }

}