package com.example.retrofitforassessment.View

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitforassessment.R
import com.example.retrofitforassessment.View.Adapter.ProductAdapter
import com.example.retrofitforassessment.ViewModel.ProductViewModel
import com.example.retrofitforassessment.databinding.ActivityProductBinding
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding
    private lateinit var productViewModel: ProductViewModel
    private lateinit var productAdapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate binding
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ViewModel
        productViewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        // Adapter
        productAdapter = ProductAdapter(mutableListOf())

        // RecyclerView
        binding.productRV.layoutManager = LinearLayoutManager(this)
        binding.productRV.adapter = productAdapter

        // Refresh button
        binding.refreshBtn.setOnClickListener {
            productViewModel.loadProducts() // instead of restarting activity
        }

        // Observe LiveData
        productViewModel.products.observe(this) { products ->
            products?.let {
                productAdapter.updateList(it) // update data in adapter
            }
        }
    }
}
