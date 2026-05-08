package com.techarena.hub.data.repository

import com.techarena.hub.data.model.Product
import com.techarena.hub.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class TCHARProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "ProArena Command Chair",
            description = "Military-grade ergonomic chair with adjustable lumbar arch, 4D armrests, and aerospace-grade foam padding. Engineered for 10+ hour sessions with zero fatigue.",
            category = ProductCategory.FURNITURE,
            price = 389.99,
            imageUrl = "https://images.unsplash.com/photo-1598550476439-6847ef8edd7d?w=800",
        ),
        Product(
            id = 2,
            title = "Apex Tactic Mechanical Keyboard",
            description = "Full-size aluminum-frame keyboard with optical linear switches, per-key ARGB illumination, and onboard macro storage. Sub-millisecond actuation for peak competitive play.",
            category = ProductCategory.PERIPHERALS,
            price = 159.99,
            imageUrl = "https://images.unsplash.com/photo-1563191911-e65bf04f39fc?w=800",
        ),
        Product(
            id = 3,
            title = "NexaVision Ultrawide 34\"",
            description = "34-inch QD-OLED curved display with 3440×1440 resolution, 175Hz refresh, 0.03ms response, and HDR1000. True blacks and infinite contrast for cinematic immersion.",
            category = ProductCategory.MONITORS,
            price = 649.99,
            imageUrl = "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=800",
        ),
        Product(
            id = 4,
            title = "SonicEdge Spatial Headset",
            description = "Open-back planar-magnetic gaming headset with discrete 7.1 decoding, detachable broadcast-grade mic, and ultra-lightweight magnesium frame. Hear every footstep.",
            category = ProductCategory.AUDIO,
            price = 119.99,
            imageUrl = "https://images.unsplash.com/photo-1599669454699-248893623440?w=800",
        ),
        Product(
            id = 5,
            title = "RiftDesk Carbon Command",
            description = "Electric height-adjustable L-shaped desk with carbon fibre laminate, integrated triple-monitor riser, and concealed cable management channels. Dual-motor lift.",
            category = ProductCategory.FURNITURE,
            price = 349.99,
            imageUrl = "https://images.unsplash.com/photo-1593640408182-31c228b20b4c?w=800",
        ),
        Product(
            id = 6,
            title = "TrackMaster Hyper Mouse",
            description = "Ultra-lightweight 58g wireless gaming mouse with 36,000 DPI sensor, 200-hour battery, and dual-mode connectivity. Asymmetric shell for ambidextrous precision.",
            category = ProductCategory.PERIPHERALS,
            price = 99.99,
            imageUrl = "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=800",
        ),
        Product(
            id = 7,
            title = "SpectraSync ARGB Kit",
            description = "Smart ambient lighting system with 5m ARGB tape, music-reactive controller, and 16.8 million colours. Sync with your GPU for immersive bias lighting.",
            category = ProductCategory.ACCESSORIES,
            price = 54.99,
            imageUrl = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800",
        ),
        Product(
            id = 8,
            title = "TactilePro 65% Hot-Swap",
            description = "Compact 65% hot-swap keyboard with gasket mount, aluminium top case, and south-facing RGB. Premium typing feel with customisable switch profiles — no solder required.",
            category = ProductCategory.PERIPHERALS,
            price = 129.99,
            imageUrl = "https://images.unsplash.com/photo-1511512578047-dfb367046420?w=800",
        ),
        Product(
            id = 9,
            title = "VaultSeat Hybrid Rocker",
            description = "Hybrid floor and pedestal gaming chair with built-in 2.1 speakers, wireless audio receiver, vibration feedback, and adjustable recline from 90° to 180°.",
            category = ProductCategory.FURNITURE,
            price = 299.99,
            imageUrl = "https://images.unsplash.com/photo-1598550476439-6847ef8edd7d?w=800",
        ),
        Product(
            id = 10,
            title = "ClearVoice Condenser Mic",
            description = "Cardioid USB condenser microphone with dual capsule array, real-time noise suppression, and zero-latency headphone monitoring. Studio clarity for streaming and comms.",
            category = ProductCategory.AUDIO,
            price = 139.99,
            imageUrl = "https://images.unsplash.com/photo-1590602847861-f357a9332bbc?w=800",
        ),
        Product(
            id = 11,
            title = "CommandPad XL Arena Mat",
            description = "900×400mm extended desk mat with micro-textured control surface, reinforced stitched border, and anti-slip suede base. Covers keyboard and mouse zones seamlessly.",
            category = ProductCategory.ACCESSORIES,
            price = 38.99,
            imageUrl = "https://images.unsplash.com/photo-1611532736597-de2d4265fba3?w=800",
        ),
        Product(
            id = 12,
            title = "ArcLight IPS 27\" 165Hz",
            description = "27-inch Fast IPS panel with 2560×1440, 165Hz adaptive sync, 1ms MPRT, and HDR400 certification. Exceptional colour accuracy for both gaming and creative work.",
            category = ProductCategory.MONITORS,
            price = 389.99,
            imageUrl = "https://images.unsplash.com/photo-1586281380117-5a60ae2050cc?w=800",
        ),
        Product(
            id = 13,
            title = "NexaCtrl Pro Elite",
            description = "Hall-effect wireless controller with mappable back paddles, adjustable trigger stops, and 45-hour battery. Competition-ready latency under 4ms via 2.4GHz dongle.",
            category = ProductCategory.PERIPHERALS,
            price = 89.99,
            imageUrl = "https://images.unsplash.com/photo-1550921464-9d6b3312e9e2?w=800",
        ),
        Product(
            id = 14,
            title = "VertexArm Dual Monitor Mount",
            description = "Full-motion dual monitor arm with independent articulating heads, integrated cable spine, and 9kg per-arm capacity. Frees your desk and eliminates neck strain instantly.",
            category = ProductCategory.ACCESSORIES,
            price = 94.99,
            imageUrl = "https://images.unsplash.com/photo-1518770660439-4636190af475?w=800",
        ),
        Product(
            id = 15,
            title = "NanoHub Pro USB-C Dock",
            description = "10-in-1 USB-C hub with 4K HDMI, 100W passthrough, SD card reader, Gigabit Ethernet, and 3 USB-A 3.2 ports. Desk-wide connectivity in one compact unit.",
            category = ProductCategory.ACCESSORIES,
            price = 64.99,
            imageUrl = "https://images.unsplash.com/photo-1625842268584-8f3296236761?w=800",
        ),
        Product(
            id = 16,
            title = "PulseAir Open-Ear Buds",
            description = "True wireless earbuds with open-ear acoustic chamber, 32-hour total battery, and game/music mode toggle. Low-latency game mode at 50ms for precise audio cues.",
            category = ProductCategory.AUDIO,
            price = 79.99,
            imageUrl = "https://images.unsplash.com/photo-1593784991095-a205069470b6?w=800",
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
