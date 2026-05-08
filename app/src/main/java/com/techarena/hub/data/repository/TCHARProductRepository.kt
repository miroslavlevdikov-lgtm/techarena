package com.techarena.hub.data.repository

import com.techarena.hub.R
import com.techarena.hub.data.model.Product
import com.techarena.hub.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class TCHARProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Gaming Chair Pro X",
            description = "Premium ergonomic gaming chair with lumbar support, adjustable armrests, and breathable mesh fabric. Built for marathon gaming sessions with maximum comfort and support.",
            category = ProductCategory.FURNITURE,
            price = 349.99,
            imageRes = R.drawable.gaming_chair,
        ),
        Product(
            id = 2,
            title = "RGB Mechanical Keyboard",
            description = "Full-size mechanical gaming keyboard with Cherry MX switches, per-key RGB backlighting, and anti-ghosting. Tactile feedback for precision typing and gaming.",
            category = ProductCategory.PERIPHERALS,
            price = 129.99,
            imageRes = R.drawable.rgb_keyboard,
        ),
        Product(
            id = 3,
            title = "Ultra-Wide Gaming Monitor 34\"",
            description = "34-inch curved ultra-wide gaming monitor with 3440x1440 resolution, 144Hz refresh rate, and 1ms response time. Immersive gaming experience with HDR support.",
            category = ProductCategory.MONITORS,
            price = 549.99,
            imageRes = R.drawable.gaming_monitor,
        ),
        Product(
            id = 4,
            title = "Wireless Gaming Mouse",
            description = "High-precision wireless gaming mouse with 25,600 DPI optical sensor, 70-hour battery life, and customisable RGB lighting. Zero-lag 2.4GHz wireless connection.",
            category = ProductCategory.PERIPHERALS,
            price = 79.99,
            imageRes = R.drawable.gaming_mouse,
        ),
        Product(
            id = 5,
            title = "Gaming Desk L-Shape",
            description = "Spacious L-shaped gaming desk with cable management grommets, monitor stand cutout, and carbon fibre surface. Built for dual-monitor and multi-peripheral setups.",
            category = ProductCategory.FURNITURE,
            price = 299.99,
            imageRes = R.drawable.gaming_desk,
        ),
        Product(
            id = 6,
            title = "7.1 Surround Headset",
            description = "Immersive 7.1 virtual surround sound gaming headset with 50mm drivers, noise-cancelling microphone, and plush memory foam ear cushions for all-day comfort.",
            category = ProductCategory.AUDIO,
            price = 89.99,
            imageRes = R.drawable.gaming_headset,
        ),
        Product(
            id = 7,
            title = "RGB LED Strip Kit",
            description = "Smart RGB LED strip kit with 5m of tape, app control, music sync, and 16 million colours. Transform your gaming setup with dynamic ambient lighting.",
            category = ProductCategory.ACCESSORIES,
            price = 34.99,
            imageRes = R.drawable.led_strip,
        ),
        Product(
            id = 8,
            title = "Gaming Mouse Pad XXL",
            description = "Extra-large gaming mouse pad with micro-textured surface for precise tracking, non-slip rubber base, and stitched edges for durability. Covers your entire desk.",
            category = ProductCategory.ACCESSORIES,
            price = 24.99,
            imageRes = R.drawable.gaming_accessories,
        ),
        Product(
            id = 9,
            title = "Streaming Webcam 4K",
            description = "Professional 4K streaming webcam with autofocus, built-in ring light, and studio-quality audio. Perfect for content creators and streamers seeking a polished look.",
            category = ProductCategory.STREAMING,
            price = 149.99,
            imageRes = R.drawable.webcam_streaming,
        ),
        Product(
            id = 10,
            title = "Controller Stand & Charger",
            description = "Dual controller charging stand with LED charge indicators, USB-C ports, and compact design. Keep your controllers organised and ready for action.",
            category = ProductCategory.ACCESSORIES,
            price = 39.99,
            imageRes = R.drawable.gaming_accessories,
        ),
        Product(
            id = 11,
            title = "Gaming Footrest",
            description = "Ergonomic gaming footrest with adjustable height and tilt, non-slip surface, and memory foam padding. Reduce fatigue and improve posture during long gaming sessions.",
            category = ProductCategory.FURNITURE,
            price = 59.99,
            imageRes = R.drawable.gaming_setup,
        ),
        Product(
            id = 12,
            title = "Cable Management Kit",
            description = "Complete cable management solution including cable clips, velcro ties, cable sleeves, and a cable box. Keep your gaming setup tidy and professional.",
            category = ProductCategory.ACCESSORIES,
            price = 19.99,
            imageRes = R.drawable.gaming_accessories,
        ),
        Product(
            id = 13,
            title = "Pro Wireless Controller",
            description = "High-performance wireless gaming controller with dual vibration motors, 40-hour battery life, and customisable button mapping. Compatible with PC and major gaming platforms.",
            category = ProductCategory.PERIPHERALS,
            price = 69.99,
            imageRes = R.drawable.gaming_accessories,
        ),
        Product(
            id = 14,
            title = "Articulating Monitor Arm",
            description = "Heavy-duty single monitor arm with full articulation, integrated cable management channels, and VESA mount compatibility. Supports monitors up to 32 inches and 9kg.",
            category = ProductCategory.FURNITURE,
            price = 89.99,
            imageRes = R.drawable.gaming_setup,
        ),
        Product(
            id = 15,
            title = "USB Streaming Microphone",
            description = "Cardioid condenser USB microphone with studio-quality audio capture, built-in pop filter, and zero-latency headphone monitoring. Ideal for streaming and content creation.",
            category = ProductCategory.STREAMING,
            price = 99.99,
            imageRes = R.drawable.webcam_streaming,
        ),
        Product(
            id = 16,
            title = "TKL Compact Keyboard",
            description = "Tenkeyless hot-swap mechanical gaming keyboard with aluminium frame and RGB underglow. Compact layout saves desk space without sacrificing tactile performance.",
            category = ProductCategory.PERIPHERALS,
            price = 109.99,
            imageRes = R.drawable.rgb_keyboard,
        ),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}
