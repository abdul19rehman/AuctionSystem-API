package onlineauctionsystem;

import onlineauctionsystem.entities.Auction;
import onlineauctionsystem.entities.User;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/auction")
public class AuctionController {

    private final AuctionService service = AuctionService.getInstance();

    // 1. Create User
    @PostMapping("/users")
    public User createUser(@RequestParam String name) {
        return service.createUser(name);
    }

    // 2. Create Auction
    @PostMapping("/create")
    public Auction createAuction(@RequestParam String itemName,
                                 @RequestParam String description,
                                 @RequestParam BigDecimal startingPrice,
                                 @RequestParam String endTime) {
        LocalDateTime parsedEndTime = LocalDateTime.parse(endTime); // must be ISO format: "2025-08-25T15:30:00"
        return service.createAuction(itemName, description, startingPrice, parsedEndTime);
    }

    // 3. View Active Auctions
    @GetMapping("/active")
    public List<Auction> viewActiveAuctions() {
        return service.viewActiveAuctions();
    }

    // 4. Place a Bid
    @PostMapping("/bid")
    public String placeBid(@RequestParam String auctionId,
                           @RequestParam String bidderId,
                           @RequestParam BigDecimal amount) {
        service.placeBid(auctionId, bidderId, amount);
        return "Bid placed successfully by user " + bidderId + " on auction " + auctionId;
    }

    // 5. End Auction (manually)
    @PostMapping("/end")
    public String endAuction(@RequestParam String auctionId) {
        service.endAuction(auctionId);
        return "Auction " + auctionId + " has been ended manually.";
    }

    // 6. Get Auction Details
    @GetMapping("/{auctionId}")
    public Auction getAuction(@PathVariable String auctionId) {
        return service.getAuction(auctionId);
    }

    // 7. Shutdown Auction System
    @PostMapping("/shutdown")
    public String shutdownSystem() {
        service.shutdown();
        return "Auction system has been shut down.";
    }
}
