package org.example.studentmanagementandacademicrecordsystemapi.pointcuts;

import org.aspectj.lang.annotation.Pointcut;

public class CommonPointcuts {

    @Pointcut("execution(* org.example.studentmanagementandacademicrecordsystemapi.service.*.*(..))")
    public void serviceLayerExecution() {}

    @Pointcut("@annotation(auditable)")
    public void auditableMethods(Auditable auditable) {}
}