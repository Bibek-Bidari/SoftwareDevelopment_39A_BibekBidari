
package com.example.myapplication.view

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil3.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.repository.ImageRepoImpl
import com.example.myapplication.viewmodel.ImageViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.ProductModel
import com.example.myapplication.repository.ProductRepoImpl
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.viewmodel.ProductViewModel
import java.util.Locale

class DashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                DashboardBody()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardBody(
    productViewModel: ProductViewModel? =
        if (LocalInspectionMode.current) null
        else remember { ProductViewModel(ProductRepoImpl()) }
) {

    val context = LocalContext.current

    var showAddDialog by remember { mutableStateOf(false) }
    var productToEdit by remember { mutableStateOf<ProductModel?>(null) }
    var productList by remember { mutableStateOf<List<ProductModel>>(emptyList()) }

    var productName by remember { mutableStateOf("") }
    var priceText by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri
    }

    val imageViewModel = remember { ImageViewModel(ImageRepoImpl()) }

    var selectedTab by remember { mutableStateOf(0) }
    var searchText by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        if (productViewModel != null) {
            ProductRepoImpl().getAllProducts { list ->
                productList = list
            }
        } else {
            productList = listOf(
                ProductModel(
                    id = "1",
                    productName = "Sample Product 1",
                    price = 19.99,
                    desc = "Sample description"
                ),
                ProductModel(
                    id = "2",
                    productName = "Sample Product 2",
                    price = 49.99,
                    desc = "Another description"
                )
            )
        }
    }

    Scaffold(

        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(
                    onClick = { showAddDialog = true },
                    containerColor = Color.Magenta,
                    contentColor = Color.White
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add Product"
                    )
                }
            }
        },

        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Magenta,
                    titleContentColor = Color.Yellow,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                ),

                title = {
                    Text(
                        when (selectedTab) {
                            0 -> "Dashboard"
                            1 -> "Search"
                            else -> "Profile"
                        }
                    )
                },

                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },

                actions = {
                    IconButton(onClick = {
                        val intent = Intent(
                            context,
                            SettingsActivity::class.java
                        )
                        context.startActivity(intent)
                    }) {
                        Icon(
                            Icons.Default.Settings,
                            contentDescription = "Settings"
                        )
                    }
                }
            )
        },

        bottomBar = {
            NavigationBar(
                containerColor = Color.White
            ) {

                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = {
                        Icon(
                            Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Search"
                        )
                    },
                    label = {
                        Text("Search")
                    }
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = {
                        val intent = Intent(context, ProfileActivity::class.java)
                        context.startActivity(intent)
                    },
                    icon = {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = "Profile"
                        )
                    },
                    label = {
                        Text("Profile")
                    }
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            when (selectedTab) {

                // HOME SCREEN
                0 -> {

                    if (productList.isEmpty()) {

                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No products found.\nTap + to add a product!",
                                fontSize = 16.sp,
                                color = Color.Gray,
                                fontWeight = FontWeight.Medium
                            )
                        }

                    } else {

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            items(
                                productList,
                                key = { it.id }
                            ) { product ->

                                ProductItemCard(
                                    product = product,
                                    onEdit = {
                                        productToEdit = product
                                    },
                                    onDelete = {

                                        if (
                                            productViewModel != null &&
                                            product.id.isNotEmpty()
                                        ) {

                                            productViewModel.deleteProduct(
                                                product.id
                                            ) { message, success ->

                                                Toast.makeText(
                                                    context,
                                                    message,
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        } else {
                                            productList = productList.filter { it.id != product.id }
                                        }
                                    }
                                )
                            }
                        }
                    }
                }

                // SEARCH SCREEN
                1 -> {

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Top,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        OutlinedTextField(
                            value = searchText,
                            onValueChange = {
                                searchText = it
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Search Products")
                            },
                            leadingIcon = {
                                Icon(
                                    Icons.Default.Search,
                                    contentDescription = "Search"
                                )
                            },
                            singleLine = true
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        val filteredProducts = productList.filter {
                            it.productName.contains(
                                searchText,
                                ignoreCase = true
                            )
                        }

                        if (filteredProducts.isEmpty()) {

                            Text(
                                text = "No products found",
                                color = Color.Gray
                            )

                        } else {

                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {

                                items(
                                    filteredProducts,
                                    key = { it.id }
                                ) { product ->

                                    ProductItemCard(
                                        product = product,
                                        onEdit = {
                                            productToEdit = product
                                        },
                                        onDelete = {

                                            if (
                                                productViewModel != null &&
                                                product.id.isNotEmpty()
                                            ) {

                                                productViewModel.deleteProduct(
                                                    product.id
                                                ) { message, success ->

                                                    Toast.makeText(
                                                        context,
                                                        message,
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                }
                                            } else {
                                                productList = productList.filter { it.id != product.id }
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                // PROFILE SCREEN
                2 -> {
                    ProfileBody2()
                }
            }
        }
    }

    // ADD PRODUCT DIALOG
    if (showAddDialog) {

        AlertDialog(

            onDismissRequest = {
                showAddDialog = false
                productName = ""
                priceText = ""
                description = ""
                selectedImageUri = null
            },

            title = {
                Text(
                    text = "Add New Product",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            },

            text = {

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFE2E8F0))
                            .clickable {
                                imagePickerLauncher.launch("image/*")
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        val uri = selectedImageUri
                        if (uri != null) {
                            AsyncImage(
                                model = uri,
                                contentDescription = "Selected Image",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Select Image",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Tap to select product image",
                                    fontSize = 13.sp,
                                    color = Color.Gray
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = productName,
                        onValueChange = {
                            productName = it
                        },
                        label = {
                            Text("Product Name")
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = priceText,
                        onValueChange = {
                            priceText = it
                        },
                        label = {
                            Text("Price ($)")
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = description,
                        onValueChange = {
                            description = it
                        },
                        label = {
                            Text("Description")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },

            confirmButton = {

                Button(
                    onClick = {

                        val trimmedName = productName.trim()
                        val parsedPrice = priceText.toDoubleOrNull()

                        if (trimmedName.isBlank()) {

                            Toast.makeText(
                                context,
                                "Please enter a product name",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else if (
                            parsedPrice == null ||
                            parsedPrice <= 0.0
                        ) {

                            Toast.makeText(
                                context,
                                "Please enter a valid price",
                                Toast.LENGTH_SHORT
                            ).show()

                        } else if (productViewModel == null) {

                            Toast.makeText(
                                context,
                                "Preview mode",
                                Toast.LENGTH_SHORT
                            ).show()

                            showAddDialog = false
                            selectedImageUri = null

                        } else {
                            val saveProduct: (String) -> Unit = { imageUrl ->
                                val newProduct = ProductModel(
                                    productName = trimmedName,
                                    price = parsedPrice,
                                    desc = description.trim(),
                                    image = imageUrl
                                )

                                productViewModel.addProduct(newProduct) { message, success ->
                                    Toast.makeText(
                                        context,
                                        message,
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    if (success) {
                                        showAddDialog = false
                                        productName = ""
                                        priceText = ""
                                        description = ""
                                        selectedImageUri = null
                                    }
                                }
                            }

                            val uri = selectedImageUri
                            if (uri != null) {
                                Toast.makeText(context, "Uploading image...", Toast.LENGTH_SHORT).show()
                                imageViewModel.uploadImage(context, uri) { uploadedUrl ->
                                    if (uploadedUrl == null) {
                                        Toast.makeText(context, "Failed to upload image", Toast.LENGTH_SHORT).show()
                                    }
                                    saveProduct(uploadedUrl ?: "")
                                }
                            } else {
                                saveProduct("")
                            }
                        }
                    }
                ) {
                    Text("Add Product")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showAddDialog = false
                        productName = ""
                        priceText = ""
                        description = ""
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    // EDIT PRODUCT DIALOG
    if (productToEdit != null) {

        val currentEditingProduct = productToEdit!!
        var editName by remember(currentEditingProduct) { mutableStateOf(currentEditingProduct.productName) }
        var editPriceText by remember(currentEditingProduct) {
            mutableStateOf(if (currentEditingProduct.price > 0.0) currentEditingProduct.price.toString() else "")
        }
        var editDescription by remember(currentEditingProduct) { mutableStateOf(currentEditingProduct.desc) }
        var editImageUri by remember(currentEditingProduct) { mutableStateOf<Uri?>(null) }

        val editImagePickerLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            editImageUri = uri
        }

        AlertDialog(
            onDismissRequest = {
                productToEdit = null
            },

            title = {
                Text(
                    text = "Edit Product",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            },

            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFE2E8F0))
                            .clickable {
                                editImagePickerLauncher.launch("image/*")
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        val uri = editImageUri
                        if (uri != null) {
                            AsyncImage(
                                model = uri,
                                contentDescription = "Selected Image",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else if (currentEditingProduct.image.isNotEmpty()) {
                            AsyncImage(
                                model = currentEditingProduct.image,
                                contentDescription = "Product Image",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Select Image",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Tap to change product image",
                                    fontSize = 13.sp,
                                    color = Color.Gray
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = editName,
                        onValueChange = { editName = it },
                        label = { Text("Product Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editPriceText,
                        onValueChange = { editPriceText = it },
                        label = { Text("Price ($)") },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Decimal
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = editDescription,
                        onValueChange = { editDescription = it },
                        label = { Text("Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },

            confirmButton = {
                Button(
                    onClick = {
                        val trimmedName = editName.trim()
                        val parsedPrice = editPriceText.toDoubleOrNull()

                        if (trimmedName.isBlank()) {
                            Toast.makeText(
                                context,
                                "Please enter a product name",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else if (parsedPrice == null || parsedPrice <= 0.0) {
                            Toast.makeText(
                                context,
                                "Please enter a valid price",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else if (productViewModel == null) {
                            productList = productList.map {
                                if (it.id == currentEditingProduct.id) {
                                    it.copy(
                                        productName = trimmedName,
                                        price = parsedPrice,
                                        desc = editDescription.trim()
                                    )
                                } else it
                            }
                            Toast.makeText(
                                context,
                                "Product updated",
                                Toast.LENGTH_SHORT
                            ).show()
                            productToEdit = null
                        } else {
                            val updateProductWithUrl: (String) -> Unit = { imageUrl ->
                                val updatedProduct = currentEditingProduct.copy(
                                    productName = trimmedName,
                                    price = parsedPrice,
                                    desc = editDescription.trim(),
                                    image = imageUrl
                                )

                                productViewModel.updateProduct(updatedProduct) { message, success ->
                                    Toast.makeText(
                                        context,
                                        message,
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    if (success) {
                                        productToEdit = null
                                    }
                                }
                            }

                            val uri = editImageUri
                            if (uri != null) {
                                Toast.makeText(context, "Uploading image...", Toast.LENGTH_SHORT).show()
                                imageViewModel.uploadImage(context, uri) { uploadedUrl ->
                                    updateProductWithUrl(uploadedUrl ?: currentEditingProduct.image)
                                }
                            } else {
                                updateProductWithUrl(currentEditingProduct.image)
                            }
                        }
                    }
                ) {
                    Text("Update Product")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        productToEdit = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

// PRODUCT CARD
@Composable
fun ProductItemCard(
    product: ProductModel,
    onEdit: () -> Unit = {},
    onDelete: () -> Unit = {}
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF8FAFC)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            if (product.image.isNotEmpty()) {
                AsyncImage(
                    model = product.image,
                    contentDescription = product.productName,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.images),
                    error = painterResource(R.drawable.images)
                )

                Spacer(modifier = Modifier.width(12.dp))
            } else {
                Image(
                    painter = painterResource(R.drawable.images),
                    contentDescription = product.productName,
                    modifier = Modifier
                        .size(70.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(12.dp))
            }

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = product.productName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                if (product.desc.isNotEmpty()) {

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = product.desc,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "$${String.format(Locale.US, "%.2f", product.price)}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Magenta
                )
            }

            Row {
                IconButton(
                    onClick = onEdit
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Product",
                        tint = Color(0xFF1976D2)
                    )
                }

                IconButton(
                    onClick = onDelete
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Product",
                        tint = Color.Red
                    )
                }
            }
        }
    }
}

// PREVIEW
@Preview(showBackground = true)
@Composable
fun DashboardPreview() {

    MyApplicationTheme {
        DashboardBody()
    }
}
