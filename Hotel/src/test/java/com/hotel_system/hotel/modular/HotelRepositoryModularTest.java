package com.hotel_system.hotel.modular;

import com.hotel_system.hotel.entity.Hotel;
import com.hotel_system.hotel.repository.HotelRepository;
import org.junit.*;
import org.junit.rules.TestName;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.Optional;

@RunWith(SpringRunner.class)
@DataJpaTest
public class HotelRepositoryModularTest {

    @Autowired
    private HotelRepository hotelRepository;

    @Rule
    public TestName testName = new TestName();

    @BeforeClass
    public static void notificationAboutTestingHasStarted(){
        System.out.println("Testing Hotel Service has started!");
    }

    @Before
    public void notificationAboutMethodHasStarted(){
        System.out.println("The method: " + testName.getMethodName() + " has started!");
    }

    @After
    public void notificationAboutMethodHasFinished(){
        System.out.println("The method " + testName.getMethodName() + " has finished!");
    }



    // 1
    @Test
    public void getAllHotelsRepositoryTesting(){
        Hotel hotel1 = new Hotel();
        Hotel hotel2 = new Hotel();

        hotel1.setName("TestName1");
        hotel2.setName("TestName2");

        hotelRepository.save(hotel1);
        hotelRepository.save(hotel2);

        List<Hotel> listOfHotels = hotelRepository.getAllHotels();

        Assert.assertNotNull(listOfHotels);
        Assert.assertEquals(2, listOfHotels.size());
        Assert.assertTrue(listOfHotels.stream().anyMatch(hotel -> hotel.getName().equals("TestName1")));
        Assert.assertTrue(listOfHotels.stream().anyMatch(hotel -> hotel.getName().equals("TestName2")));
    }


    // 2
    @Test
    public void getHotelByIdRepositoryTesting(){
        Hotel hotel = new Hotel();
        hotel.setName("TestName");

        hotelRepository.save(hotel);

        Optional<Hotel> resultHotel = hotelRepository.getHotelById(hotel.getId());

        Assert.assertTrue(resultHotel.isPresent());
        Assert.assertEquals(hotel.getId(), resultHotel.get().getId());
        Assert.assertEquals(hotel.getName(), resultHotel.get().getName());
    }

}
