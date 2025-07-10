package com.techelevator.auctions.controller;

import com.techelevator.auctions.dao.AuctionDao;
import com.techelevator.auctions.dao.MemoryAuctionDao;
import com.techelevator.auctions.model.Auction;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/auctions")
public class AuctionController {

    private AuctionDao auctionDao;

    public AuctionController() {
        this.auctionDao = new MemoryAuctionDao();
    }
    /*@RequestMapping(method = RequestMethod.GET)
    public List<Auction> list(@RequestParam String searchTerm) {
        if (searchTerm != null) {
            return auctionDao.getAuctionsByTitle(searchTerm);
        } else {
            return auctionDao.getAuctions();
        }
    }*/
    @RequestMapping(method = RequestMethod.GET)
    public List<Auction> list(@RequestParam(name = "title_like", defaultValue = "") String title,
                              @RequestParam(name = "currentBid_lte", defaultValue = "0") double maxBid
    ) {
        boolean hasTitle = !title.isEmpty();
        boolean hasMaxBid = maxBid > 0;

        if (hasTitle && hasMaxBid) {
            return auctionDao.getAuctionsByTitleAndMaxBid(title, maxBid);
        } else if (hasTitle) {
            return auctionDao.getAuctionsByTitle(title);
        } else if (hasMaxBid) {
            return auctionDao.getAuctionsByMaxBid(maxBid);
        } else {
            return auctionDao.getAuctions();
        }
    }
    @RequestMapping(path = "/{id}", method = RequestMethod.GET)
    public Auction get(@PathVariable int id){
        return auctionDao.getAuctionById(id);
    }
    @RequestMapping(method = RequestMethod.POST)
    public Auction create(@RequestBody Auction auction) {
        return auctionDao.createAuction(auction);
    }

}
