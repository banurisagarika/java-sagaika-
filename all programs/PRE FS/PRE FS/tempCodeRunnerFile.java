       switch(s)
        {
            case "UP":m=(m==0?0:m-1);
            break;
            case "DOWN":m=(m==n-1?n-1:m+1);
            break;
            case "LEFT":g=(g==0?0:g-1);
            break;
            case "RIGHT":g=(g==n-1?n-1:g+1);
            break;
            default:
            break;
        }