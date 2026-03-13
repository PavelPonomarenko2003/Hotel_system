package com.hotel_system.hotel.modular;

import com.hotel_system.hotel.controller.HotelController;
import com.hotel_system.hotel.entity.Hotel;
import com.hotel_system.hotel.service.HotelService;
import org.junit.*;
import org.junit.rules.TestName;
import org.junit.runner.RunWith;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;


import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


import java.util.Arrays;


@RunWith(SpringRunner.class)
@WebMvcTest(HotelController.class)
public class HotelControllerModularTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HotelService hotelService;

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
    public void getAllHotelsControllerTesting() throws Exception {
        Hotel hotel1 = new Hotel();
        hotel1.setId(1L);
        hotel1.setName("TestName");

        when(hotelService.getAllHotels()).thenReturn(Arrays.asList(hotel1));

        mockMvc.perform(get("/property-view/all-hotels"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("TestName"));
    }


    // 2
    @Test
    public void getCertainHotelByIdControllerTesting() throws Exception {
        Hotel hotel = new Hotel();
        hotel.setId(1L);
        hotel.setName("TestName");

        when(hotelService.getCertainHotelById(1L)).thenReturn(hotel);


        mockMvc.perform(get("/property-view/certain-hotel/{id}", 1))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("TestName"))
                .andExpect(jsonPath("$.id").value(1L));
    }





}
