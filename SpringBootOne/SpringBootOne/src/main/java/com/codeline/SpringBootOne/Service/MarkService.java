package com.codeline.SpringBootOne.Service;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Department;
import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.Entities.Mark;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import com.codeline.SpringBootOne.Repositories.CourseRepository;
import com.codeline.SpringBootOne.Repositories.InstructorRepository;
import com.codeline.SpringBootOne.Repositories.MarkRepository;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.MarkCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.MarkCreateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MarkService {
    @Autowired
    MarkRepository markRepository;
    @Autowired
    CourseRepository courseRepository;

//    public Mark saveMark(Mark mark){
//        mark.setCreateDate(new Date());
//        mark.setIsActive(Boolean.TRUE);
//        return markRepository.save(mark);
//    }

    public List<Mark> getAllMark(){
        return markRepository.findAll();
    }

    public Mark getById(Integer id) throws Exception{
        Mark existingMark=markRepository.findById(id).get();
        if(existingMark!=null && existingMark.getIsActive()){
            return existingMark;
        }else{
            throw new Exception("Bad Request");
        }
    }

    public Mark updateMark(Mark mark)throws Exception{
        Mark existingMark=markRepository.findById(mark.getId()).get();
        if(existingMark!=null && existingMark.getIsActive()){
            mark.setUpdateDate(new Date());
            return markRepository.save(mark);
        }else{
            throw new Exception("Bad Request");
        }
    }

    public Mark deleteMark(Integer id)throws Exception{
        Mark existingMark=markRepository.findById(id).get();
        if(existingMark!=null && existingMark.getIsActive()){
            existingMark.setUpdateDate(new Date());
            existingMark.setIsActive(Boolean.FALSE);
            return markRepository.save(existingMark);
        }else{
            throw new Exception("Bad Request");
        }
    }

    public MarkCreateResponse saveMark(MarkCreateRequest request) throws Exception {
        Mark mark = MarkCreateRequest.convertToMark(request);
        mark.setCreateDate(new Date());
        mark.setIsActive(Boolean.TRUE);


        //Course course = courseRepository.getCourseById(request.getMarkCourseId());
/*        if (HelperUtils.isNotNull(course)) {
            mark.setCourse(course);
        } else {
            throw new Exception(Constants.MARK_CREATE_REQUEST_COURSE_ID_NOT_VALID);
        }*/

        return MarkCreateResponse.convertToMarkResponse(markRepository.save(mark));
    }
}
