package com.hotel_system.hotel.modular;

import com.hotel_system.hotel.entity.Amenity;
import com.hotel_system.hotel.entity.Hotel;
import com.hotel_system.hotel.exception.DatabaseException;
import com.hotel_system.hotel.exception.IncorrectDataException;
import com.hotel_system.hotel.repository.HotelRepository;
import com.hotel_system.hotel.service.AmenityService;
import com.hotel_system.hotel.service.HotelService;
import org.junit.*;
import org.junit.rules.TestName;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class HotelServiceModularTest {

    @Rule
    public TestName testName = new TestName();

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private AmenityService amenityService;

    @InjectMocks
    private HotelService hotelService;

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
    public void getAllHotelsServiceTesting() {
        Hotel hotel1 = new Hotel();
        Hotel hotel2 = new Hotel();

        List<Hotel> listOfHotels = new ArrayList<>(List.of(hotel1, hotel2));

        // Stubbing
        when(hotelRepository.getAllHotels()).thenReturn(listOfHotels);

        List<Hotel> listOfResult = hotelService.getAllHotels();

        Assert.assertNotNull(listOfResult);
        Assert.assertEquals(2, listOfResult.size());
        Assert.assertEquals(listOfHotels, listOfResult);

        verify(hotelRepository, atLeastOnce()).getAllHotels();
    }

    @Test(expected = DatabaseException.class)
    public void getAllHotelsServiceTestExceptionThrowing(){
        List<Hotel> emptyList = Collections.emptyList();

        when(hotelRepository.getAllHotels()).thenReturn(emptyList);

        // to check on verify()
        Assert.assertThrows(DatabaseException.class, () -> {
            hotelService.getAllHotels();
        });

        verify(hotelRepository).getAllHotels();

        hotelService.getAllHotels();
    }


    // 2
    @Test
    public void getCertainHotelByIdServiceTesting(){
        Long id = 100L;
        Hotel hotel = new Hotel();
        hotel.setId(id);
        hotel.setName("TestingHotel");

        when(hotelRepository.getHotelById(id)).thenReturn(Optional.of(hotel));

        Hotel result = hotelService.getCertainHotelById(id);

        assertNotNull(result);
        assertEquals("TestingHotel", result.getName());
        assertEquals(id, result.getId());

        verify(hotelRepository, atLeastOnce()).getHotelById(id);
    }


    // 3
    // Similar logic about returning hotels by other parameters
    @Test
    public void getHotelsByNameServiceTesting(){
        Hotel hotel1 = new Hotel();
        Hotel hotel2 = new Hotel();

        hotel1.setId(1L);
        hotel1.setName("TestName");
        hotel2.setId(2L);
        hotel2.setName("TestName");

        List<Hotel> listOfHotels = Arrays.asList(hotel1, hotel2);

        when(hotelRepository.getHotelsByName("TestName")).thenReturn(listOfHotels);

        List<Hotel> resulListOfHotels  = hotelService
                .getHotelsByCertainParameter("TestName", null, null, null, null);

        assertNotNull(resulListOfHotels);
        assertEquals(2, resulListOfHotels.size());
        assertEquals(resulListOfHotels, listOfHotels);
    }

    @Test(expected = IncorrectDataException.class)
    public void getHotelsByCertainParametersServiceTestExceptionThrowing(){
        hotelService.getHotelsByCertainParameter(null, null, null, null, null);
    }


    // 4
    @Test
    public void createNewHotelServiceTesting(){
        Hotel hotel = new Hotel();
        hotel.setName("TestName");

        when(hotelRepository.save(hotel)).thenReturn(hotel);

        Hotel result = hotelService.createNewHotel(hotel);

        assertNotNull(result);
        assertEquals("TestName", result.getName());

        verify(hotelRepository, atLeastOnce()).save(hotel);

    }


    // 5
    @Test
    public void addAmenitiesToTheHotelServiceTesting(){
        Long hotelId = 1L;
        List<String> amenities = Arrays.asList("Wi-Fi", "Pool");

        Hotel hotel = new Hotel();
        hotel.setId(hotelId);
        hotel.setAmenities(new HashSet<>());

        Amenity amenity1 = new Amenity("Wi-Fi");
        Amenity amenity2 = new Amenity("Pool");

        when(hotelRepository.getHotelById(hotelId)).thenReturn(Optional.of(hotel));
        when(amenityService.getOrCreateAmenity("Wi-Fi")).thenReturn(amenity1);
        when(amenityService.getOrCreateAmenity("Pool")).thenReturn(amenity2);
        when(hotelRepository.save(any(Hotel.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Hotel result = hotelService.addAmenitiesToTheHotel(hotelId, amenities);

        assertNotNull(result);
        assertEquals(2, result.getAmenities().size());
        assertTrue(result.getAmenities().contains(amenity1));
        assertTrue(result.getAmenities().contains(amenity2));

        verify(hotelRepository).getHotelById(hotelId);
        verify(amenityService).getOrCreateAmenity("Wi-Fi");
        verify(amenityService).getOrCreateAmenity("Pool");
        verify(hotelRepository).save(hotel);
    }






}
