package np.com.prahladpanthi.tasker.controller;

import np.com.prahladpanthi.tasker.utils.APIConstants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(APIConstants.TASK)
public class TaskController {

    @GetMapping(APIConstants.TEST)
    public ResponseEntity<String> test() {
        return new ResponseEntity<>("Success", HttpStatus.OK);
    }

}
